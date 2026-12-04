package com.example.laporkampus

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class GreetingTest {
    @Test
    fun greetReturnsCustomName() {
        assertEquals("Halo, M Faza Prasetyo!", Greeting().greet())
    }

    @Test
    fun platformInfoIsNotBlank() {
        assertTrue(Greeting().platformInfo().isNotBlank())
    }
}
