package com.saax.armchairconquerors

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.saax.armchairconquerors.data.GameMan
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

    fun upgradeReapPower() {
        if (game.souls >= game.soulsClickCost) {
            game.souls -= game.soulsClickCost
            game.soulsClickPower++
            game.soulsClickLevel++
        }
    }

    fun upgradeCritChance() {
        if (game.souls >= game.critChanceCost) {
            game.souls -= game.critChanceCost
            game.critChance++
            game.critChanceLevel++
        }
    }

    fun upgradeCritCMulti() {
        if (game.souls >= game.critClickCost) {
            game.souls -= game.critClickCost
            game.critClickMulti++
            game.critClickLevel++
        }
    }

    fun upgradeShakePower() {
        if (game.souls >- game.soulsShakeCost) {
            game.souls -= game.soulsShakeCost
            game.soulsShakePower++
            game.soulsShakeLevel++
        }
    }
}
