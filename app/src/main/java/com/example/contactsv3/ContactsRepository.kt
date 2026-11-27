package com.example.contactsv3

import androidx.lifecycle.LiveData

/** Separateur entre le ViewModel et le DAO SQLite. */
class ContactsRepository(private val dao: ContactDao) {

    val contacts: LiveData<List<Contact>> = dao.getAll()

    suspend fun count(): Int = dao.count()

    suspend fun insertAll(contacts: List<Contact>) = dao.insertAll(contacts)

    suspend fun upsert(contact: Contact) = dao.upsert(contact)

    suspend fun getById(id: String): Contact? = dao.getById(id)
}
