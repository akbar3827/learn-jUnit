package org.example.app

import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Timeout
import org.junit.jupiter.api.parallel.Execution
import org.junit.jupiter.api.parallel.ExecutionMode
import kotlin.jvm.Throws

@Execution(ExecutionMode.CONCURRENT) // untuk mengeksekusi test secara parallel
class TimeOutInTest {

    @Test
    @Timeout(value = 5)
    fun testTimeout1() {
        Thread.sleep(2000)
    }
    @Test
    @Timeout(value = 5)
    fun testTimeout2() {
        Thread.sleep(2000)
    }
    @Test
    @Timeout(value = 5)
    fun testTimeout3() {
        Thread.sleep(2000)
    }
}