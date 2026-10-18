package com.movielist.tmdb.ui

import kotlinx.coroutines.CancellationException

/**
 * Runs [block] and turns any failure into null, for requests a screen can do
 * without (a cast list, a trailer, the genre filter). Cancellation is the
 * exception: it is rethrown, or the coroutine would carry on as if it had
 * not been cancelled.
 */
internal suspend fun <T> orNull(block: suspend () -> T): T? = try {
    block()
} catch (cancellation: CancellationException) {
    throw cancellation
} catch (_: Throwable) {
    null
}
