package no.fylgja.app

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log

class CoverageReceiver : BroadcastReceiver() {
    companion object {
        private const val TAG = "CoverageReceiver"
        const val ACTION_COVERAGE_FOUND = "no.fylgja.app.COVERAGE_FOUND"

        /// Set by senders that have already started the alert themselves, so
        /// the same detection does not produce two overlapping alarms.
        const val EXTRA_ALERT_ALREADY_STARTED = "alert_already_started"
    }

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != ACTION_COVERAGE_FOUND) {
            Log.w(TAG, "Ignoring unexpected action: ${intent.action}")
            return
        }

        if (intent.getBooleanExtra(EXTRA_ALERT_ALREADY_STARTED, false)) {
            Log.d(TAG, "Alert already started by the sender - not starting a second one")
            return
        }

        try {
            NotificationHelper(context).showCoverageNotification()
            Log.d(TAG, "Coverage notification triggered")
        } catch (e: Exception) {
            Log.e(TAG, "Error showing coverage notification", e)
        }
    }
}
