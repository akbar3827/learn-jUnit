package org.example.app

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.mockito.Mockito

// mocking secara sederhananya dalah object tiruan
// framework untuk melakukan mocking ada framework Mockito yang sangat popular di Java, dan bisa digunakan kotlin.
// https://mockito.org/
// org.mockito:mockito-junit-jupiter:[your version]


class Mocking {

    @Test fun MockingTest() {
        val list = Mockito.mock(List::class.java) as List<String>
        Mockito.`when`(list.get(0)).thenReturn("AKBAR")
        Mockito.`when`(list.get(1)).thenReturn("GANTENG")

        assertEquals("AKBAR", list.get(0))
        assertEquals("GANTENG", list.get(1))
        assertEquals("GANTENG", list.get(1))

        Mockito.verify(list, Mockito.times(2)).get(1)
        Mockito.verify(list, Mockito.times(1)).get(0)
    }
}