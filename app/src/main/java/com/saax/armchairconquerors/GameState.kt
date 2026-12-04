package com.saax.armchairconquerors

data class GameState(
    // System
    var souls: Int = 0,
    var totalsoulscollected: Int = 0,
    var totalclicks: Int = 0,

    // Clicks
    var soulsClickPower: Int = 1,
    var soulsClickLevel: Int = 1,
    var soulsClickCost: Int = 25



)
