#Requires -RunAsAdministrator
[CmdletBinding()]
param(
    [ValidateRange(30,900)][int]$Seconds=900,
    [ValidateRange(0,65535)][int]$Port=0
)
. "$PSScriptRoot\Common.ps1"
Assert-Administrator
$python = Join-Path (Split-Path $PSScriptRoot) '.venv\Scripts\python.exe'
if (-not (Test-Path $python)) { throw 'Create the project virtual environment and install the package first.' }
$state=Get-Content (Join-Path $script:StateRoot 'installation.json') -Raw | ConvertFrom-Json
if($state.phase -ne 'installed'){throw 'The Windows bridge installation is not complete.'}
$active=Join-Path $script:StateRoot 'pairing.txt'
function Test-PortListening([int]$p) {
    return @(Get-NetTCPConnection -State Listen -LocalPort $p -ErrorAction SilentlyContinue).Count -gt 0
}
# A live pairing process always serves its landing page on 8080.
if(Test-PortListening 8080) {
    if((Test-Path $active) -and -not ((Get-Content $active -Raw).StartsWith('https://qrbridge.invalid/'))) {
        Write-Host 'An enrollment QR is already active. Displaying it with its original expiry:'
        Invoke-Checked $python @('-m','qrbridge','--show-active',$active)
        Write-Host "PNG image: $script:StateRoot\pairing.png"
        return
    }
    throw 'An older pairing process is still running. Close that old pairing window, then run this script again. New QR codes open a real browser page.'
}
if(Test-Path $active){Remove-Item $active -Force -ErrorAction SilentlyContinue}
if($Port -ne 0) {
    if(Test-PortListening $Port){throw "Port $Port is already occupied. Choose another -Port or close whatever holds it."}
} else {
    $Port = 8443
    if(Test-PortListening $Port) {
        # 8443 is held by something else (for example tailscaled). Fall back to a free port.
        $Port = 0
        foreach($candidate in 9443..9452) {
            if(-not (Test-PortListening $candidate)) { $Port = $candidate; break }
        }
        if($Port -eq 0){throw 'Port 8443 is occupied and no fallback port in 9443-9452 is free. Pass -Port explicitly.'}
        Write-Host "Port 8443 is occupied; using port $Port instead."
    }
}
Write-Host "Creating a QR valid for $Seconds seconds on port $Port. PNG image: $script:StateRoot\pairing.png"
try {
    if($state.ingressPolicy -eq 'Firewall') {
        New-NetFirewallRule -Name 'QrBridge-Pairing' -DisplayName 'QR Bridge temporary pairing' -Direction Inbound -Action Allow -Protocol TCP -LocalPort $Port,8080 -RemoteAddress '100.64.0.0/10' -Profile Any | Out-Null
    }
    Invoke-Checked $python @('-m','qrbridge','--port',"$Port",'--ttl',"$Seconds")
} finally {
    if($state.ingressPolicy -eq 'Firewall') {Get-NetFirewallRule -Name 'QrBridge-Pairing' -ErrorAction SilentlyContinue | Remove-NetFirewallRule}
}
