[CmdletBinding()]
param(
    [ValidateSet('Debug','Release','Test','Lint')][string]$Action='Release',
    [string]$StudioRoot='F:\backup\windowsapps\installed\AndroidStudio',
    [string]$BuildTemp='F:\study\.qrbridge-build-tmp',
    [string]$JavaHome,
    [string]$SdkRoot,
    [string]$GradleHome
)
$ErrorActionPreference='Stop'
$project=Split-Path $PSScriptRoot
$app=Join-Path $project 'android-app'
$names=@('JAVA_HOME','ANDROID_HOME','GRADLE_USER_HOME','JAVA_TOOL_OPTIONS','TEMP','TMP','QRBRIDGE_STOREPASS','ORG_GRADLE_PROJECT_keystoreFile','ORG_GRADLE_PROJECT_keystoreAlias','ORG_GRADLE_PROJECT_keystorePassword')
$previous=@{}
foreach($name in $names){$previous[$name]=[Environment]::GetEnvironmentVariable($name,'Process')}
try {
    $env:JAVA_HOME=if($JavaHome){$JavaHome}else{Join-Path $StudioRoot 'android-studio\jbr'}
    $env:ANDROID_HOME=if($SdkRoot){$SdkRoot}else{Join-Path $StudioRoot 'android-sdk'}
    $env:GRADLE_USER_HOME=if($GradleHome){$GradleHome}else{Join-Path $StudioRoot 'portable-data\gradle'}
    New-Item -ItemType Directory -Force $BuildTemp | Out-Null
    $env:TEMP=$BuildTemp; $env:TMP=$BuildTemp
    $env:JAVA_TOOL_OPTIONS="-Djava.net.preferIPv4Stack=true -Djava.io.tmpdir=$BuildTemp -Djdk.net.unixdomain.tmpdir=$BuildTemp"
    if($Action -eq 'Release') {
        $state=Join-Path $env:ProgramData 'QrPowerShellConnect'
        if(-not(Test-Path -LiteralPath (Join-Path $state 'installation.json'))){throw 'Install the Windows bridge first so signing material uses its protected state directory.'}
        $secrets=Join-Path $state 'android-signing.json'
        $keystore=Join-Path $state 'android-release.p12'
        if(-not(Test-Path -LiteralPath $secrets -PathType Leaf) -or -not(Test-Path -LiteralPath $keystore -PathType Leaf)) {
            throw 'Original release signing files are missing. Restore android-release.p12 and android-signing.json from the protected backup. Do not generate replacements for an update.'
        }
        $signing=Get-Content -LiteralPath $secrets -Raw | ConvertFrom-Json
        if([string]::IsNullOrWhiteSpace($signing.password)) { throw 'Original signing password is missing. Restore android-signing.json from backup.' }
        $env:QRBRIDGE_STOREPASS=$signing.password
        $versionPattern='(?m)^\s*versionName\s*=\s*"(\d+\.\d+\.\d+)"\s*$'
        $versions=[regex]::Matches((Get-Content -LiteralPath (Join-Path $app 'app\build.gradle.kts') -Raw),$versionPattern)
        if($versions.Count -ne 1) { throw 'Could not determine the release version from app/build.gradle.kts.' }
        $versionName=$versions[0].Groups[1].Value
        $env:ORG_GRADLE_PROJECT_keystoreFile=$keystore
        $env:ORG_GRADLE_PROJECT_keystoreAlias='powershell-connect'
        $env:ORG_GRADLE_PROJECT_keystorePassword=$signing.password
    }
    [string[]]$tasks=@(switch($Action){
        'Debug' { @(':app:assembleOssDebug') }
        'Release' { @(':app:assembleOssRelease') }
        'Test' { @(':app:testOssDebugUnitTest','--tests','org.connectbot.bridge.*','--tests','org.connectbot.service.TerminalKeyListenerTest') }
        'Lint' { @(':app:lintOssRelease') }
    })
    & "$app\gradlew.bat" -p $app @tasks --console=plain --no-configuration-cache
    if($LASTEXITCODE -ne 0){throw "Android $Action failed"}
    if($Action -eq 'Release') {
        $destination=Join-Path $project "dist\PowerShell-Connect-$versionName.apk"
        New-Item -ItemType Directory -Force (Split-Path $destination) | Out-Null
        Copy-Item -LiteralPath "$app\app\build\outputs\apk\oss\release\app-oss-release.apk" -Destination $destination -Force
        (Get-FileHash -LiteralPath $destination -Algorithm SHA256).Hash | Set-Content "$destination.sha256"
        Write-Host "APK: $destination"
    }
} finally {foreach($name in $names){[Environment]::SetEnvironmentVariable($name,$previous[$name],'Process')}}
