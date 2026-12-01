package com.dominion.mobile.data

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.dominion.mobile.data.remote.MobileIntent
import com.dominion.mobile.data.remote.MobileAction
import com.dominion.mobile.data.remote.MobileJournal
import com.dominion.mobile.data.remote.MobileJournalEntry
import com.dominion.mobile.data.local.EncryptedRecordStore
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MobileFeatureDeviceTest {
    @Test fun encryptedOperationJournalSurvivesReopen() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val key = "dominion-test-" + java.util.UUID.randomUUID()
        val value = MobileJournal(listOf(MobileJournalEntry(
            MobileIntent.create("owner", MobileAction.MESSAGE,"peer","실제 저장 테스트"))))
        try {
            EncryptedRecordStore(context,key,MobileJournal::class.java).save(value)
            assertEquals(value,EncryptedRecordStore(context,key,MobileJournal::class.java).load())
            assertFalse(context.getSharedPreferences(key,Context.MODE_PRIVATE)
                .getString("sealed","").orEmpty().contains("실제 저장 테스트"))
        } finally {
            EncryptedRecordStore(context,key,MobileJournal::class.java).clear()
            context.deleteSharedPreferences(key)
            java.security.KeyStore.getInstance("AndroidKeyStore").apply { load(null); deleteEntry("$key.aes.v1") }
        }
    }

}
