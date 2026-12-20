package br.com.leonardo.appcore.data.local.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entity representing a personal profile stored in Room database table.
 */
@Entity(tableName = "PersonalProfile")
data class PersonalProfileEntity(
    @PrimaryKey
    val id: String,
    val cpf: String,
    val name: String,
    val city: String,
    val dateOfBirth: Long,
    val active: Boolean = true,
    val photo: String? = null,
)
