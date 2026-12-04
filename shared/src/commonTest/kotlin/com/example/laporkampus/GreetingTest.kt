package com.example.laporkampus

import kotlin.test.Test
import kotlin.test.assertTrue

class GreetingTest {
    @Test
    fun greetIsNotEmpty() {
        assertTrue(Greeting().greet().isNotEmpty())
    }
}
