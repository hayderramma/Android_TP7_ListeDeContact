package com.example.contactsv3

/** Jeu de donnees initial insere dans SQLite au premier lancement uniquement. */
object SeedContacts {
    val contacts = listOf(
        Contact(
            id = "c1",
            nom = "Dubois",
            prenom = "Marie",
            telephone = "0612345678",
            email = "marie.dubois@example.com",
            latitude = 48.8566,
            longitude = 2.3522
        ),
        Contact(
            id = "c2",
            nom = "Martin",
            prenom = "Lucas",
            telephone = "0623456789",
            email = "lucas.martin@example.com",
            latitude = 45.7640,
            longitude = 4.8357
        ),
        Contact(
            id = "c3",
            nom = "Bernard",
            prenom = "Sophie",
            telephone = "0634567890",
            email = "sophie.bernard@example.com",
            latitude = 43.2965,
            longitude = 5.3698
        ),
        Contact(
            id = "c4",
            nom = "Petit",
            prenom = "Hugo",
            telephone = "0645678901",
            email = "hugo.petit@example.com"
            // Aucune position : cas "coordonnees absentes" a tester.
        ),
        Contact(
            id = "c5",
            nom = "Moreau",
            prenom = "Emma",
            telephone = "0656789012",
            email = "emma.moreau@example.com",
            latitude = 50.6292,
            longitude = 3.0573
        )
    )
}
