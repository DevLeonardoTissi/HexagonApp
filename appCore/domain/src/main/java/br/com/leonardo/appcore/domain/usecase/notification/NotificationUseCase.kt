package br.com.leonardo.appcore.domain.usecase.notification

import android.app.PendingIntent

/**
 * Use case interface for managing and dispatching system notifications.
 */
interface NotificationUseCase {
    /**
     * Dispatches a notification.
     */
    fun show(
        titleStringId: Int,
        descriptionStringId: Int,
        img: String? = null,
        iconId: Int,
        isOnGoing: Boolean? = null,
        isAutoCancel: Boolean? = null,
        progress: Int? = null,
        exclusiveId: Int? = null,
        actionIcon: Int? = null,
        actionTitle: String? = null,
        actionIntent: PendingIntent? = null,
        secondActionIcon: Int? = null,
        secondActionTitle: String? = null,
        secondActionIntent: PendingIntent? = null,
        contentIntent: PendingIntent? = null,
    )

    /**
     * Cancels a specific notification.
     */
    fun cancel(exclusiveId: Int? = null)

    /**
     * Cancels all notifications.
     */
    fun cancelAll()
}
