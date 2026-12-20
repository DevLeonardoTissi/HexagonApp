package br.com.leonardo.appcore.domain.model

import java.util.UUID

/**
 * Pure domain model representing a personal profile.
 *
 * @property id Unique record identifier.
 * @property cpf Profile CPF document number.
 * @property name Profile full name.
 * @property city Profile city.
 * @property dateOfBirth Date of birth timestamp in milliseconds.
 * @property active Flag indicating whether profile is active.
 * @property photo Optional profile avatar image URL.
 */
data class PersonalProfile(
    val id: String = UUID.randomUUID().toString(),
    val cpf: String,
    val name: String,
    val city: String,
    val dateOfBirth: Long,
    val active: Boolean = true,
    val photo: String? = null,
)
