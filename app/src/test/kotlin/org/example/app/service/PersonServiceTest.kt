package org.example.app.service

import com.sun.jdi.event.ExceptionEvent
import org.example.app.model.Person
import org.example.app.repository.PersonRepository
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.api.extension.ExtendWith
import org.junit.jupiter.api.extension.Extensions
import org.mockito.Mock
import org.mockito.Mockito
import org.mockito.junit.jupiter.MockitoExtension


@Extensions(value = [ExtendWith(MockitoExtension::class)])
class PersonServiceTest {

    @Mock
    lateinit var personRepository: PersonRepository
    lateinit var personService: PersonService

    @BeforeEach
    fun beforeEach() {
        personService = PersonService(personRepository)
    }

    @Test
    fun testPersonIsNotValid() {
        assertThrows<IllegalArgumentException> {
            personService.get("")
        }
    }
    @Test
    fun testPersonIsEmpty() {
        assertThrows<Exception> {
            personService.get("not found")
        }
    }
    @Test
    fun testPersonIsValid() {
        Mockito.`when`(personRepository.selectedById("akbar"))
            .thenReturn(Person("akbar","MOH. AKBAR KURNIAWAN", 17))

        val person = personService.get("akbar")
        assertEquals("akbar", person.id)
        assertEquals("MOH. AKBAR KURNIAWAN", person.name)
        assertEquals(17, person.age)
    }

    @Test
    fun testRegisterPersonIsBlank() {
        assertThrows<IllegalArgumentException> {
            personService.registerPerson("", 0)
        }
    }
    @Test
    fun testRegisterPersonIsValid() {
        val person = personService.registerPerson("akbarrrrr", 17)

        assertEquals("akbarrrrr", person.name)

        Mockito.verify(personRepository, Mockito.times(1))
            .insert(person)
    }
}