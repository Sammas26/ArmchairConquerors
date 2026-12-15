package com.saax.armchairconquerors

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.saax.armchairconquerors.data.GameMan
import java.lang.Math.pow
import kotlin.random.Random

class MainViewModel(private val savedState: SavedStateHandle) : ViewModel() {

    private val game = GameMan.gamestate
    fun clickSouls() {

        var eSouls = game.soulsClickPower

        if (critChance()) {
            eSouls *= game.critClickMulti
        }

        game.souls += eSouls
        game.totalsoulscollected += eSouls
    }

    fun shakeSouls() {

        game.souls += game.soulsShakePower
        game.totalsoulscollected += game.soulsShakePower
    }

    fun shakeDoubler() {

        game.souls += game.soulsShakePower * 2
        game.totalsoulscollected += game.soulsShakePower * 2
    }

    fun critChance(): Boolean {
        val roll = Random.nextInt(1, 101)

        return roll <= game.critChance

    }

    fun genRatSouls() {
        game.souls += game.workerRatAmount * game.workerRatPower
        game.totalsoulscollected += game.workerRatAmount * game.workerRatPower
    }

    fun costGrowth(cost: Int, exponent: Double, level: Int): Int {
        var newCost: Int
        newCost = (cost * pow(exponent, level.toDouble())).toInt()
        return newCost
    }

    fun upgradeReapPower() {
        if (game.souls >= game.soulsClickCost) {
            game.souls -= game.soulsClickCost
            game.soulsClickPower++
            game.soulsClickLevel++
            game.soulsClickCost = costGrowth(game.soulsClickCost, 1.07, game.soulsClickLevel)
        }
    }

    fun upgradeCritChance() {
        if (game.souls >= game.critChanceCost) {
            game.souls -= game.critChanceCost
            game.critChance++
            game.critChanceLevel++
            game.critChanceCost = costGrowth(game.critChanceCost, 1.2, game.critChanceLevel)
        }
    }

    fun upgradeCritCMulti() {
        if (game.souls >= game.critClickCost) {
            game.souls -= game.critClickCost
            game.critClickMulti++
            game.critClickLevel++
            game.critClickCost = costGrowth(game.critClickCost, 1.5, game.critClickLevel)
        }
    }

    fun upgradeShakePower() {
        if (game.souls >- game.soulsShakeCost) {
            game.souls -= game.soulsShakeCost
            game.soulsShakePower++
            game.soulsShakeLevel++
            game.soulsShakeCost = costGrowth(game.soulsShakeCost, 1.1, game.soulsShakeLevel)
        }
    }

    fun buyRat() {
        if (game.souls >= game.workerRatCost) {
            game.souls -= game.workerRatCost
            game.workerRatAmount++
            game.workerRatCost = costGrowth(game.workerRatCost, 1.1, game.workerRatAmount)
        }
    }
}
