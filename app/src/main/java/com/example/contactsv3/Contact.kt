package com.example.contactsv3

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

/**
 * Modele unique de l'application et table SQLite "contacts".
 * Toute l'interface (liste, detail, carte) est alimentee a partir de ce modele.
 */
@Entity(tableName = "contacts")
data class Contact(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),
    val nom: String = "",
    val prenom: String = "",
    val telephone: String = "",
    val email: String = "",
    val photoUri: String? = null,
    val latitude: Double? = null,
    val longitude: Double? = null
) {
    // Proprietes calculees : Room les ignore automatiquement (pas de champ de stockage).
    val nomComplet: String
        get() = listOf(prenom, nom).filter { it.isNotBlank() }.joinToString(" ")

    val aPosition: Boolean
        get() = latitude != null && longitude != null
}
