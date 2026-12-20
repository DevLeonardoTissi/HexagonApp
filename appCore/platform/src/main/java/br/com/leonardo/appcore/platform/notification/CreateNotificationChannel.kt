package br.com.leonardo.appcore.platform.notification

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.media.AudioAttributes
import android.net.Uri
import androidx.core.net.toUri

/**
 * Creates and configures the default application notification channel on Android system service.
 *
 * @property context Application context used for accessing resources.
 * @property manager System [NotificationManager] for registering the notification channel.
 */
class CreateNotificationChannel(
    private val context: Context,
    private val manager: NotificationManager,
) {
    /**
     * Registers the notification channel with custom sound and importance settings.
     */
    fun create() {
        val nameRes = context.resources.getIdentifier("channel_name", "string", context.packageName)
        val descRes = context.resources.getIdentifier("channel_description", "string", context.packageName)
        val name = context.getString(nameRes)
        val description = context.getString(descRes)
        val importance = NotificationManager.IMPORTANCE_DEFAULT

        val channel =
            NotificationChannel(NOTIFICATIONS_CHANNEL_IDENTIFIER, name, importance)
                .apply {
                    setDescription(description)
                    setSound(getCustomNotificationSoundUri(), getCustomNotificationSoundAttributes())
                }

        manager.createNotificationChannel(channel)
    }

    private fun getCustomNotificationSoundUri(): Uri =
        "android.resource://${context.packageName}/raw/notification_custom_sound".toUri()

    private fun getCustomNotificationSoundAttributes(): AudioAttributes =
        AudioAttributes
            .Builder()
            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
            .setUsage(AudioAttributes.USAGE_NOTIFICATION)
            .build()

    companion object {
        /**
         * Unique channel identifier for main application notifications.
         */
        const val NOTIFICATIONS_CHANNEL_IDENTIFIER = "a11d082b-8a27-4b8f-a5bc-5a17aced5cfc"
    }
}
