package com.saax.armchairconquerors

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class UpgradeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_upgrades)

        val upgradeSoulsClick: Button = findViewById(R.id.upgradethatshit_button)
        val upgradeLevelText: TextView = findViewById(R.id.upgrade_level)

        val gamestate = GameState()


        upgradeSoulsClick.setOnClickListener {
            // When clicked change LEVEL
            // When clicked increase SoulsPerClick +num
            // Check if player has enough Souls
            // If yes then subtract cost from Souls
            // increase SoulsPerClick number
            // Change level x + 1

            if (GameMan.gamestate.souls >= GameMan.gamestate.soulsClickCost) {
                GameMan.gamestate.souls -= GameMan.gamestate.soulsClickCost
                GameMan.gamestate.soulsClickPower++
                GameMan.gamestate.soulsClickLevel++

                upgradeLevelText.text = "Level ${GameMan.gamestate.soulsClickLevel}"
            }




        }


    }
}