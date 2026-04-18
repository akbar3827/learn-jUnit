package org.example.app.repository

import org.example.app.model.Person

interface PersonRepository {

    fun insert(person: Person)

    fun selectedById(id: String): Person?
}