package com.saax.armchairconquerors

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel

class MainViewModel(private val savedState: SavedStateHandle) : ViewModel() {


    fun clickSouls() {
        GameMan.gamestate.souls += GameMan.gamestate.soulsClickPower
        // add updateUI here
    }


}