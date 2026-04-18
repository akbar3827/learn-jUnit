package org.example.app

import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test

/* Nested kegunaannya adalah untuk menjalankan unit class didalam unit class karena by default jika ada inner
class, maka inner classnya tidak dieksekusi juga. ini berguna bila kita memiliki unit method yang masif.
*/

class NestedTest {

    @Test
    fun test1() {

    }

    @Nested
    inner class NestedTest {
        @Test
        fun test2() {

        }
    }
}