/*
 * ConnectBot: simple, powerful, open-source SSH client for Android
 * Copyright 2026 Kenny Root
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.connectbot.data.migration

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import kotlinx.coroutines.test.runTest
import org.connectbot.di.DatabaseModule
import org.json.JSONObject
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import java.io.File

@RunWith(RobolectricTestRunner::class)
class BridgeUpgradeMigrationTest {
    @Test
    fun version20PreservesBridgeHostAndWrappedPrivateKey() = runTest {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val name = "connectbot.db"
        val keyId = "00000000-0000-0000-0000-000000000001"
        val hostId = "00000000-0000-0000-0000-000000000002"
        // Sentinel bytes, not real key material. This test checks preservation, not decryption.
        val wrapped = "PSKEY1".toByteArray(Charsets.US_ASCII) + ByteArray(48) { it.toByte() }
        val schema = JSONObject(File("schemas/org.connectbot.data.ConnectBotDatabase/20.json").readText())
            .getJSONObject("database")
        context.deleteDatabase(name)
        try {
            context.openOrCreateDatabase(name, Context.MODE_PRIVATE, null).use { db ->
                val entities = schema.getJSONArray("entities")
                for (i in 0 until entities.length()) {
                    val entity = entities.getJSONObject(i)
                    val table = entity.getString("tableName")
                    db.execSQL(entity.getString("createSql").replace("\${TABLE_NAME}", table))
                    val indices = entity.optJSONArray("indices") ?: continue
                    for (j in 0 until indices.length()) {
                        db.execSQL(indices.getJSONObject(j).getString("createSql").replace("\${TABLE_NAME}", table))
                    }
                }
                val queries = schema.getJSONArray("setupQueries")
                for (i in 0 until queries.length()) db.execSQL(queries.getString(i))
                db.execSQL(
                    "INSERT INTO pubkeys (id, nickname, type, private_key, public_key, encrypted, startup, confirmation, " +
                        "created_date, storage_type, allow_backup) VALUES (?, 'PowerShell phone', 'Ed25519', ?, ?, 0, 1, 0, 123, 'EXPORTABLE', 0)",
                    arrayOf(keyId, wrapped, byteArrayOf(1, 2, 3)),
                )
                db.execSQL(
                    "INSERT INTO hosts (id, nickname, protocol, hostname, username, port, last_connect, use_keys, " +
                        "pubkey_id, want_session, compression, stay_connected, quick_disconnect, scrollback_lines, " +
                        "use_ctrl_alt_as_meta_key) VALUES (?, 'Windows', 'ssh', 'example.com', 'alice', 2222, 123, 1, ?, 1, 0, 1, 0, 140, 0)",
                    arrayOf(hostId, keyId),
                )
                db.version = 20
            }
            DatabaseModule.provideConnectBotDatabase(context).use { database ->
                val host = database.hostDao().getAll().single()
                val key = database.pubkeyDao().getStartupKeys().single()
                assertEquals(hostId, host.id.toString())
                assertEquals("Windows", host.nickname)
                assertEquals(key.id, host.pubkeyId)
                assertEquals(keyId, key.id.toString())
                assertFalse(key.encrypted)
                assertArrayEquals(wrapped, key.privateKey)
                val db = database.openHelper.writableDatabase
                assertEquals(22, db.version)
                db.query("PRAGMA foreign_key_check").use { assertFalse(it.moveToFirst()) }
            }
        } finally {
            context.deleteDatabase(name)
        }
    }
}
