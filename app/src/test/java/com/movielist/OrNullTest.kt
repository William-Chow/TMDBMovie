package com.movielist

import com.movielist.tmdb.ui.orNull
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Test
import java.io.IOException

class OrNullTest {

    @Test
    fun aResult_isPassedThrough_andAFailureBecomesNull(): Unit = runBlocking {
        assertEquals(42, orNull { 42 })
        assertNull(orNull<Int> { throw IOException("offline") })
    }

    @Test
    fun cancellation_isRethrown_notTurnedIntoNull() {
        assertThrows(CancellationException::class.java) {
            runBlocking { orNull<Int> { throw CancellationException("cancelled") } }
        }
    }
}
