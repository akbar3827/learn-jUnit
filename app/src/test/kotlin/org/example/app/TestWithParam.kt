package org.example.app

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.MethodSource
import org.junit.jupiter.params.provider.ValueSource

class TestWithParam {

    companion object {
        @JvmStatic
        fun parametersource(): Array<Int> {
            return arrayOf(1, 2, 3)
        }
    }

    @ParameterizedTest
    @ValueSource(ints = [1,2,3,4,5])
    fun test1(value: Int) {
        val result = value + value
        println(result)
        assertEquals(result, value + value)
    }

    @ParameterizedTest
    @MethodSource(value = ["parametersource"])
    fun test2(value: Int) {
        val result = value + value
        println(result)
        assertEquals(result, value + value)
    }
}