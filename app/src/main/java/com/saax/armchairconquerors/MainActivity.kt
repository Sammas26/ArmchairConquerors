package com.saax.armchairconquerors

import android.content.Intent
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import android.os.SystemClock
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.State
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.saax.armchairconquerors.data.GameMan
import com.saax.armchairconquerors.databinding.ActivityMainBinding
import com.saax.armchairconquerors.databinding.ActivityUpgradesBinding
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.sqrt

class MainActivity : AppCompatActivity(), SensorEventListener {

    private lateinit var sensorManager: SensorManager
    private var accelerometer: Sensor? = null

    private val skakeThreshold = 18f
    private val doubleSkakeThreshold = 28f
    private val skakeCooldown = 100L
    private var lastSkakeTime = 0L

    private val mainViewModel: MainViewModel by viewModels()

    private val game = GameMan.gamestate

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        sensorManager = getSystemService(SENSOR_SERVICE) as SensorManager
        accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)


        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        gameLoop()

        addUpgrade(
            name = "REAP Power",
            description = "+1 Souls per tap",
            getLevel = { game.soulsClickLevel },
            getCost = { game.soulsClickCost },
            onUpgrade = { mainViewModel.upgradeReapPower() }
        )

        addUpgrade(
            name = "Shake Power",
            description = "Increase Souls during shake",
            getLevel = { game.soulsShakeLevel },
            getCost = { game.soulsShakeCost },
            onUpgrade = { mainViewModel.upgradeShakePower()}
        )

        addUpgrade(
            name = "Critical Chance",
            description = "Increase Critical hit Chance",
            getLevel = { game.critChanceLevel },
            getCost = { game.critChanceCost },
            onUpgrade = { mainViewModel.upgradeCritChance() }
        )

        addUpgrade(
            name = "Critical Multi",
            description = "Increase Critical hit Multi",
            getLevel = { game.critClickMulti },
            getCost = { game.critClickCost },
            onUpgrade = { mainViewModel.upgradeCritCMulti() }
        )

        addUpgrade(
            name = "The Rats",
            description = "They will generate +Souls/s",
            getLevel = { game.workerRatAmount },
            getCost = { game.workerRatCost },
            onUpgrade = { mainViewModel.buyRat() }
        )


        //val clickForSouls: Button = findViewById(R.id.makesouls_button)
        //val upgradeactvity: Button = findViewById(R.id.upgrades_button)
        //totalSouls = findViewById(R.id.totalsouls_number)

        // Below code updates the total souls value on the screen.

        binding.makesoulsButton.setOnClickListener {
            mainViewModel.clickSouls()
            updateUI()
        }

        /*
        binding.upgradesButton.setOnClickListener {
            val intent = Intent(this, UpgradeActivity::class.java)
            startActivity(intent)
        }
         */
    }

    private fun gameLoop() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                while (true) {
                    delay(1000)

                    mainViewModel.genRatSouls()

                    updateUI()
                }
            }
        }
    }

    private fun addUpgrade(
        name: String,
        description: String,
        getLevel: () -> Int,
        getCost: () -> Int,
        onUpgrade: () -> Unit
    ) {
        val upgradeBinding = ActivityUpgradesBinding.inflate(
            layoutInflater,
            binding.upgradeArea,
            false
        )

        upgradeBinding.upgradeName.text = name
        upgradeBinding.upgradeDescription.text = description

        upgradeBinding.upgradeLevel.text = "Level ${getLevel()}"
        upgradeBinding.upgradethatshitButton.text = "Upgrade (${getCost()})"

        upgradeBinding.upgradethatshitButton.setOnClickListener {

            onUpgrade()

            upgradeBinding.upgradeLevel.text = "Level ${getLevel()}"
            upgradeBinding.upgradethatshitButton.text = "Upgrade (${getCost()})"

            updateUI()
        }

        binding.upgradeArea.addView(upgradeBinding.root)
    }

    override fun onResume() {
        super.onResume()

        sensorManager.registerListener(this, accelerometer, SensorManager.SENSOR_DELAY_GAME)
        updateUI()
    }

    override fun onPause() {
        super.onPause()
        sensorManager.unregisterListener(this)
    }

    private fun updateUI() {
        binding.totalsoulsNumber.text = game.souls.toString()
    }

    override fun onSensorChanged(event: SensorEvent?) {
        if (event == null) return

        val x = event.values[0]
        val y = event.values[1]
        val z = event.values[2]

        val acceleration = sqrt( x * x + y * y + z * z)

        val cTime = SystemClock.elapsedRealtime()

        // cTime - Lasttimeskake >= Sakecooldown


        if (cTime - lastSkakeTime >= skakeCooldown) {
            if (acceleration >= doubleSkakeThreshold) {
                mainViewModel.shakeDoubler()
                lastSkakeTime = cTime
                updateUI()
            } else if (acceleration >= skakeThreshold) {
                mainViewModel.shakeSouls()
                lastSkakeTime = cTime
                updateUI()
            }
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {
        // dont need
    }

}