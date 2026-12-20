package br.com.leonardo.appcore.domain.usecase.battery

/**
 * Use case interface for monitoring device battery status.
 */
interface BatteryMonitorUseCase {
    /**
     * Starts battery monitoring.
     */
    fun monitor(batteryLevelChange: (Boolean) -> Unit)

    /**
     * Registers battery broadcast receiver.
     */
    fun registerReceiver()

    /**
     * Unregisters battery broadcast receiver.
     */
    fun unregisterReceiver()
}
