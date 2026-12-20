package br.com.leonardo.appcore.data.local.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entity representing application user preferences stored in Room database.
 */
@Entity(tableName = "Settings")
data class SettingsEntity(
    @PrimaryKey
    val id: Int = 1,
    val darkMode: Boolean = false,
    val showNotification: Boolean = false,
)
