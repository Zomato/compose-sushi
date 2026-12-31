package com.zomato.sushi.core

/**
 * The Sushi text sizes, spacing and corner radius as plain numbers, without any UI toolkit types.
 *
 * This is the single place where these sizes are defined. UI toolkits build their own
 * size types from these values.
 */
object SushiDimenValues {

    /** Text sizes, in sp */
    val TextSize050 = 10
    val TextSize100 = 12
    val TextSize200 = 13
    val TextSize300 = 14
    val TextSize400 = 16
    val TextSize500 = 18
    val TextSize600 = 20
    val TextSize700 = 22
    val TextSize800 = 25
    val TextSize900 = 28

    /** Spacing, in dp */
    val SpacingFemto = 0
    val SpacingPico = 1
    val SpacingNano = 2
    val SpacingMicro = 4
    val SpacingMini = 6
    val SpacingMacro = 8
    val SpacingLarge = 10
    val SpacingBase = 12
    val SpacingExtra = 16
    val SpacingLoose = 24
    val SpacingAlone = 32

    /** Common layout sizes, in dp */
    val CornerRadius = 8
    val SpacingPageSide = SpacingBase
    val SpacingBetween = SpacingMicro
    val SpacingBetweenLarge = SpacingMini
    val SpacingBetweenSmall = SpacingNano
}
