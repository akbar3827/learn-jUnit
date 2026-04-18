package org.example.app

import org.junit.jupiter.api.MethodOrderer
import org.junit.jupiter.api.Order
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.TestMethodOrder

/* secara default UnitTest dijalankan secara random, tapi kalau mau mengurutkannya bisa menggunakan
 annotation @TestMethodOrder, jika ingin urutannya dari atas sampai bawah bisa menggunakan
  Alphanumeric, jika ingin urutannya disesuaikan dengan yang kita mau
  bisa menggunakan OrderAnnotation.
 */

@TestMethodOrder(MethodOrderer.OrderAnnotation::class)
class OrderTest {
    @Order(3)
    @Test fun method1() {
        println("Test method1")
    }
    @Order(1)
    @Test fun method2() {
        println("Test method2")
    }
    @Order(2)
    @Test fun method3() {
        println("Test method3")
    }
}