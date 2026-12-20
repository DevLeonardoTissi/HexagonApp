package br.com.leonardo.appcore.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import br.com.leonardo.appcore.data.local.database.dao.PersonalProfileDao
import br.com.leonardo.appcore.data.local.database.dao.SettingsDAO
import br.com.leonardo.appcore.data.local.model.PersonalProfileEntity
import br.com.leonardo.appcore.data.local.model.SettingsEntity

/**
 * Main Room database for local persistence of profiles and app settings.
 */
@Database(entities = [PersonalProfileEntity::class, SettingsEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    /** Accessor for [PersonalProfileDao]. */
    abstract val personalProfileDao: PersonalProfileDao

    /** Accessor for [SettingsDAO]. */
    abstract val settingsDao: SettingsDAO
}
