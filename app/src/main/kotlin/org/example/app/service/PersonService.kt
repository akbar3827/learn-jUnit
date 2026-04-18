package org.example.app.service

import org.example.app.model.Person
import org.example.app.repository.PersonRepository
import java.util.UUID

class PersonService(private val personRepository: PersonRepository) {

    fun get(id: String): Person {
        if(id.isEmpty()) {
            throw IllegalArgumentException("ID should not be empty")
        }

        val person = personRepository.selectedById(id)
         if (person != null) {
            return person
        } else {
             throw Exception("person not found")
         }
    }

    fun registerPerson(name: String, age: Int): Person {
        if (name.isEmpty()) {
            throw IllegalArgumentException("Name should not be empty")
        }

        val id = UUID.randomUUID().toString()
        val person = Person(id, name, age)
        personRepository.insert(person)
        return person
    }
}