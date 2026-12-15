package com.saax.armchairconquerors.data

data class GameState(
    // System
    var souls: Int = 0,
    var totalsoulscollected: Int = 0,
    var totalclicks: Int = 0,

    // Clicks
    var soulsClickPower: Int = 1,
    var soulsClickLevel: Int = 1,
    var soulsClickCost: Int = 25,

    //Critical Click
    var critClickMulti: Int = 1,
    var critClickLevel: Int = 1,
    var critClickCost: Int = 100,

    // Critical Chance
    var critChance: Int = 1,
    var critChanceLevel: Int = 1,
    var critChanceCost: Int = 1000,

    // Shake
    var soulsShakePower: Int = 1,
    var soulsShakeLevel: Int = 1,
    var soulsShakeCost: Int = 150,

    // Rat Worker
    var workerRatPower: Int = 1,
    var workerRatAmount: Int = 0,
    var workerRatCost: Int = 10,
)
