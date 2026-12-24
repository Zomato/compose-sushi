package com.zomato.sushi.core

/**
 * The Sushi color palette as plain ARGB numbers, without any UI toolkit types.
 *
 * This is the single place where the palette is defined. UI toolkits build their own
 * color types from these values.
 */
object SushiColorValues {
    val PureBlack = 0xFF000000
    val Black = 0xFF1C1C1C
    val White = 0xFFFFFFFF
    val Transparent = 0x00000000L

    val Grey050 = 0xFFF8F9FC
    val Grey100 = 0xFFF2F4F7
    val Grey200 = 0xFFE6E9EF
    val Grey300 = 0xFFD0D4DC
    val Grey400 = 0xFFAFB4C0
    val Grey500 = 0xFF9197A6
    val Grey600 = 0xFF767C8F
    val Grey700 = 0xFF596378
    val Grey800 = 0xFF414A5D
    val Grey900 = 0xFF293142

    val Red050 = 0xFFFFF6F7
    val Red100 = 0xFFFFEDEF
    val Red200 = 0xFFFFDBE0
    val Red300 = 0xFFFFB1C0
    val Red400 = 0xFFFF7E8B
    val Red500 = 0xFFEF4F5F
    val Red600 = 0xFFCF4A57
    val Red700 = 0xFFAF3D49
    val Red800 = 0xFF71282F
    val Red900 = 0xFF2E191B

    val Green050 = 0xFFEDFAF1
    val Green100 = 0xFFD8F5DF
    val Green200 = 0xFFB1EAC2
    val Green300 = 0xFF7FD99A
    val Green400 = 0xFF0CB667
    val Green500 = 0xFF009A51
    val Green600 = 0xFF108145
    val Green700 = 0xFF1D653C
    val Green800 = 0xFF12522E
    val Green900 = 0xFF15281D

    val Blue050 = 0xFFEFF4FE
    val Blue100 = 0xFFDEE9FE
    val Blue200 = 0xFFCDDEFF
    val Blue300 = 0xFFA9C9FF
    val Blue400 = 0xFF6DAAFB
    val Blue500 = 0xFF256FEF
    val Blue600 = 0xFF1656C6
    val Blue700 = 0xFF1649A1
    val Blue800 = 0xFF14346B
    val Blue900 = 0xFF122340

    val Yellow050 = 0xFFFFF9E5
    val Yellow100 = 0xFFFAECBD
    val Yellow200 = 0xFFF9E190
    val Yellow300 = 0xFFF7D35F
    val Yellow400 = 0xFFE4B925
    val Yellow500 = 0xFFD6A600
    val Yellow600 = 0xFFA5820A
    val Yellow700 = 0xFF846910
    val Yellow800 = 0xFF5F4D11
    val Yellow900 = 0xFF393218

// Purple

    val Purple050 = 0xFFFBF8FE
    val Purple100 = 0xFFF2ECFF
    val Purple200 = 0xFFDFD2F9
    val Purple300 = 0xFFB99FEE
    val Purple400 = 0xFF9271D6
    val Purple500 = 0xFF6F4AB9
    val Purple600 = 0xFF5C4095
    val Purple700 = 0xFF4D357C
    val Purple800 = 0xFF3C2C5F
    val Purple900 = 0xFF2B2140

    // Indigo
    val Indigo050 = 0xFFF4F6FB
    val Indigo100 = 0xFFE8EAF5
    val Indigo200 = 0xFFB3BADA
    val Indigo300 = 0xFF717DBA
    val Indigo400 = 0xFF3C4886
    val Indigo500 = 0xFF2C3875
    val Indigo600 = 0xFF242F64
    val Indigo700 = 0xFF1A2456
    val Indigo800 = 0xFF192045
    val Indigo900 = 0xFF060B23

    // Brown
    val Brown050 = 0xFFFAF5F3
    val Brown100 = 0xFFEBD9D2
    val Brown200 = 0xFFC49C8E
    val Brown300 = 0xFFB57962
    val Brown400 = 0xFFA45C41
    val Brown500 = 0xFF864129
    val Brown600 = 0xFF64311E
    val Brown700 = 0xFF41251B
    val Brown800 = 0xFF341B12
    val Brown900 = 0xFF29120A

    // Cider
    val Cider050 = 0xFFFFFBF7
    val Cider100 = 0xFFFDF5E9
    val Cider200 = 0xFFF5D7A7
    val Cider300 = 0xFFE4B96E
    val Cider400 = 0xFFD1A44D
    val Cider500 = 0xFFB48535
    val Cider600 = 0xFF9F6E1A
    val Cider700 = 0xFF80540F
    val Cider800 = 0xFF68440F
    val Cider900 = 0xFF2E210D

    // Teal
    val Teal050 = 0xFFF6FCFC
    val Teal100 = 0xFFE5F3F3
    val Teal200 = 0xFFB6DEE0
    val Teal300 = 0xFF7ACDCD
    val Teal400 = 0xFF12A2AB
    val Teal500 = 0xFF119199
    val Teal600 = 0xFF0A757C
    val Teal700 = 0xFF0A6166
    val Teal800 = 0xFF034F50
    val Teal900 = 0xFF003331

    // Orange
    val Orange050 = 0xFFFEFCF9
    val Orange100 = 0xFFFFF1E6
    val Orange200 = 0xFFF9D0A9
    val Orange300 = 0xFFF4A266
    val Orange400 = 0xFFED8449
    val Orange500 = 0xFFE86C37
    val Orange600 = 0xFFCC511C
    val Orange700 = 0xFFA9411E
    val Orange800 = 0xFF813318
    val Orange900 = 0xFF491908

    // Pink
    val Pink050 = 0xFFFFF7FA
    val Pink100 = 0xFFFFEDF3
    val Pink200 = 0xFFFFD8E5
    val Pink300 = 0xFFFFADC9
    val Pink400 = 0xFFFF6E9E
    val Pink500 = 0xFFEB447C
    val Pink600 = 0xFFD92662
    val Pink700 = 0xFFC2134E
    val Pink800 = 0xFF770229
    val Pink900 = 0xFF4E041D

    // Lime
    val Lime050 = 0xFFF7FEEA
    val Lime100 = 0xFFEFFADC
    val Lime200 = 0xFFDFF5BA
    val Lime300 = 0xFFCCEB96
    val Lime400 = 0xFFB6E06C
    val Lime500 = 0xFF97C24E
    val Lime600 = 0xFF759937
    val Lime700 = 0xFF5E7A2C
    val Lime800 = 0xFF3D5224
    val Lime900 = 0xFF2A331B

    // Corn
    val Corn050 = 0xFFFFFCEB
    val Corn100 = 0xFFFFF6C2
    val Corn200 = 0xFFFFF3AB
    val Corn300 = 0xFFFFF099
    val Corn400 = 0xFFFFEC89
    val Corn500 = 0xFFFFEA7A
    val Corn600 = 0xFFFFE767
    val Corn700 = 0xFFF8CB46
    val Corn800 = 0xFFDDBC09
    val Corn900 = 0xFF8D7800

    // Avacado
    val Avacado050 = 0xFFECFFEC
    val Avacado100 = 0xFFC5F8B9
    val Avacado200 = 0xFFA0E388
    val Avacado300 = 0xFF78D470
    val Avacado400 = 0xFF3AC050
    val Avacado500 = 0xFF20B038
    val Avacado600 = 0xFF129E29
    val Avacado700 = 0xFF0C831F
    val Avacado800 = 0xFF116D1F
    val Avacado900 = 0xFF064711

    // Gold Colors
    val Gold050 = 0xFFFFFEFC
    val Gold100 = 0xFFFEF3E0
    val Gold200 = 0xFFFFEAC4
    val Gold300 = 0xFFE9C789
    val Gold400 = 0xFFE5C384
    val Gold500 = 0xFFE6B966
    val Gold600 = 0xFFB58E48
    val Gold700 = 0xFF996F25
    val Gold800 = 0xFF976D23
    val Gold900 = 0xFF8C6115

    // Onion Colors
    val Onion050 = 0xFFFCF7FC
    val Onion100 = 0xFFF8ECF7
    val Onion200 = 0xFFE7B1E1
    val Onion300 = 0xFFD57BCC
    val Onion400 = 0xFFC954BD
    val Onion500 = 0xFFB82EA5
    val Onion600 = 0xFF9E1A8C
    val Onion700 = 0xFF7D1269
    val Onion800 = 0xFF670F56
    val Onion900 = 0xFF400B36

    // Charcoal Colors
    val Charcoal050 = 0xFFF0F0F0
    val Charcoal100 = 0xFFE8E8E8
    val Charcoal200 = 0xFFDDDDDD
    val Charcoal300 = 0xFFBBBBBB
    val Charcoal400 = 0xFFA6A6A6
    val Charcoal500 = 0xFF868686
    val Charcoal600 = 0xFF727272
    val Charcoal700 = 0xFF5E5E5E
    val Charcoal800 = 0xFF4B4B4B
    val Charcoal900 = 0xFF2E2E2E

    // Honey Colors
    val Honey050 = 0xFFFDF2DC
    val Honey100 = 0xFFFBE5B6
    val Honey200 = 0xFFFFD688
    val Honey300 = 0xFFF6BC2F
    val Honey400 = 0xFFD79900
    val Honey500 = 0xFFB97502
    val Honey600 = 0xFF9F6402
    val Honey700 = 0xFF845201
    val Honey800 = 0xFF6B4100
    val Honey900 = 0xFF392300

    // Tangerine Colors
    val Tangerine050 = 0xFFFFF0E9
    val Tangerine100 = 0xFFFEE2D4
    val Tangerine200 = 0xFFFFD3BC
    val Tangerine300 = 0xFFFFB48C
    val Tangerine400 = 0xFFFC823A
    val Tangerine500 = 0xFFE65300
    val Tangerine600 = 0xFFC54600
    val Tangerine700 = 0xFFA33B04
    val Tangerine800 = 0xFF823006
    val Tangerine900 = 0xFF461A00

    // Slate Colors
    val Slate050 = 0xFFFAFAFA
    val Slate100 = 0xFFF4F4F5
    val Slate200 = 0xFFEAEAEB
    val Slate300 = 0xFFCACACE
    val Slate400 = 0xFF95959D
    val Slate500 = 0xFF62626A
    val Slate600 = 0xFF43434C
    val Slate700 = 0xFF2F2F37
    val Slate800 = 0xFF202027
    val Slate900 = 0xFF17171C

    //lemon
    val Lemon050 = 0xFFFEFDF2
    val Lemon100 = 0xFFFCFAD4
    val Lemon200 = 0xFFF8F4C0
    val Lemon300 = 0xFFF9F29C
    val Lemon400 = 0xFFF7EE7B
    val Lemon500 = 0xFFF5EA5A
    val Lemon600 = 0xFFDBCE3B
    val Lemon700 = 0xFFC3B513
    val Lemon800 = 0xFF4E490E
    val Lemon900 = 0xFF2F2D1E

    // Rating Colors
    val Rating1 = Red600
    val Rating2 = Yellow500
    val Rating3 = Lime500
    val Rating4 = Lime700
    val Rating5 = Lime900
    val RatingUnchecked = Grey500
}
