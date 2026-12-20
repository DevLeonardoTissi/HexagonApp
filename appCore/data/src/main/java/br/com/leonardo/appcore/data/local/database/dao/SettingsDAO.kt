package br.com.leonardo.appcore.data.local.database.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Update
import br.com.leonardo.appcore.data.local.model.SettingsEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object (DAO) for application [SettingsEntity] database operations.
 */
@Dao
interface SettingsDAO {
    /** Updates stored application settings. */
    @Update
    suspend fun updateSettings(settings: SettingsEntity)

    /** Observes current application settings. */
    @Query("SELECT * FROM settings")
    fun searchSettings(): Flow<SettingsEntity>
}
