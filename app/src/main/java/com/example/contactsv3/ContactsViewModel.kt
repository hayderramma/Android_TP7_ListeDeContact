package com.example.contactsv3

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.Observer
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

/**
 * ViewModel partage au niveau de l'activite.
 * La source de verite est desormais la base SQLite (Room) : le ViewModel
 * expose le LiveData du DAO et garde un cache local pour la recherche par id.
 */
class ContactsViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = ContactsRepository(ContactDatabase.get(application).contactDao())

    val contacts: LiveData<List<Contact>> = repository.contacts

    private var cache: List<Contact> = emptyList()
    private val cacheObserver = Observer<List<Contact>> { cache = it }

    init {
        contacts.observeForever(cacheObserver)

        // Seed unique : les contacts de demonstration ne sont inserts que si
        // la table est vide, donc les modifications survivent au redemarrage.
        viewModelScope.launch {
            if (repository.count() == 0) {
                repository.insertAll(SeedContacts.contacts)
            }
        }
    }

    /** Recherche synchrone dans le cache alimente par SQLite. */
    fun getById(id: String): Contact? = cache.firstOrNull { it.id == id }

    /** Ecriture asynchrone ; le LiveData du DAO rafraichit ensuite la liste. */
    fun update(contact: Contact) {
        viewModelScope.launch { repository.upsert(contact) }
    }

    override fun onCleared() {
        contacts.removeObserver(cacheObserver)
        super.onCleared()
    }
}
