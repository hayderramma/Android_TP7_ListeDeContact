package com.example.contactsv3

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

/** Acces SQLite a la table contacts. */
@Dao
interface ContactDao {

    /** LiveData : la liste se rafraichit automatiquement apres chaque ecriture. */
    @Query("SELECT * FROM contacts ORDER BY nom COLLATE NOCASE ASC, prenom COLLATE NOCASE ASC")
    fun getAll(): LiveData<List<Contact>>

    @Query("SELECT * FROM contacts WHERE id = :id LIMIT 1")
    suspend fun getById(id: String): Contact?

    @Query("SELECT COUNT(*) FROM contacts")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(contacts: List<Contact>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(contact: Contact)
}
