package com.zomato.sushi.compose.foundation

/**
 * Marks declarations that are public only so that Sushi's own modules can share them.
 *
 * They can change or disappear in any release, so apps should not use them.
 */
@RequiresOptIn(
    level = RequiresOptIn.Level.ERROR,
    message = "This is internal to Sushi's own modules and can change or be removed without notice."
)
@Target(
    AnnotationTarget.CLASS,
    AnnotationTarget.FUNCTION,
    AnnotationTarget.PROPERTY
)
@Retention(AnnotationRetention.BINARY)
annotation class InternalSushiApi
