package org.example.app

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.TestInstance


@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class LiveCycleTest {
    var counter = 0

    @Test
    fun test1() {
        counter++
        println(counter) // result 1 if not use PER_CLASS
    }

    @Test
    fun test2() {
        counter++
        println(counter) // result 1 if not use PER_CLASS
    }

    @Test
    fun test3() {
        counter++
        println(counter) // result 1 if not use PER_CLASS
    }

    @Test
    fun test4() {
        counter++
        println(counter) // result 1 if not use PER_CLASS
    }

}