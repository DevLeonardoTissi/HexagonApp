package br.com.leonardo.appcore.domain.usecase.permission

/**
 * Use case interface for checking notification permission status.
 */
interface CheckNotificationPermissionUseCase {
    /**
     * Checks if notification permission should be requested.
     */
    operator fun invoke(): Boolean
}
