package br.com.leonardo.appcore.domain.model

/**
 * Domain model representing application user preferences.
 *
 * @property id Primary key (fixed default = 1 for single row settings).
 * @property darkMode Flag indicating dark theme preference.
 * @property showNotification Flag indicating notification preferences.
 */
data class Settings(
    val id: Int = 1,
    val darkMode: Boolean = false,
    val showNotification: Boolean = false,
)
