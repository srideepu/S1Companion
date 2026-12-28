package com.s1companion.app

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {
    private val bg = Color.rgb(9, 13, 20)
    private val panel = Color.rgb(20, 27, 38)
    private val muted = Color.rgb(151, 163, 180)
    private val accent = Color.rgb(255, 159, 28)
    private lateinit var batteryText: TextView
    private lateinit var rangeText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bg)
            setPadding(dp(20), dp(18), dp(20), dp(20))
        }
        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        scroll.addView(content)

        val header = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }
        val brand = TextView(this).apply {
            text = "S1 COMPANION\nOLA S1 PRO • GEN 1"
            setTextColor(Color.WHITE); textSize = 19f; setTypeface(null, 1)
        }
        header.addView(brand, LinearLayout.LayoutParams(0, -2, 1f))
        val tag = TextView(this).apply {
            text = "PHONE EDITION"; textSize = 10f; setTextColor(accent)
            setPadding(dp(10), dp(7), dp(10), dp(7)); setBackgroundColor(panel)
        }
        header.addView(tag)
        content.addView(header)
        addSpace(content, 22)

        val hero = card()
        hero.orientation = LinearLayout.VERTICAL
        val cap = label("YOUR SCOOTER", 11f, muted)
        hero.addView(cap)
        val speed = TextView(this).apply {
            text = "READY"; textSize = 38f; setTextColor(Color.WHITE); setTypeface(null, 1)
        }
        hero.addView(speed)
        hero.addView(label("Companion dashboard • Demo data", 12f, muted))
        addSpace(hero, 20)
        val metrics = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        val batteryCol = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        batteryCol.addView(label("BATTERY", 10f, muted))
        batteryText = value("75%")
        batteryCol.addView(batteryText)
        val rangeCol = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        rangeCol.addView(label("EST. RANGE", 10f, muted))
        rangeText = value("90 km")
        rangeCol.addView(rangeText)
        metrics.addView(batteryCol, LinearLayout.LayoutParams(0, -2, 1f))
        metrics.addView(rangeCol, LinearLayout.LayoutParams(0, -2, 1f))
        hero.addView(metrics)
        addSpace(hero, 14)
        hero.addView(label("Demo values only — not connected to the scooter.", 11f, muted))
        content.addView(hero)

        addSpace(content, 18)
        content.addView(section("QUICK ACCESS"))
        addSpace(content, 10)
        val nav = actionButton("Navigate with Google Maps", "Open destination search in Maps") {
            launch(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com/maps/search/?api=1&query=")))
        }
        content.addView(nav)
        addSpace(content, 9)
        content.addView(actionButton("Open music", "Launch your phone's music app") {
            val i = packageManager.getLaunchIntentForPackage("com.google.android.apps.youtube.music")
                ?: packageManager.getLaunchIntentForPackage("com.spotify.music")
            if (i != null) launch(i) else Toast.makeText(this, "Install a music app first", Toast.LENGTH_SHORT).show()
        })
        addSpace(content, 9)
        content.addView(actionButton("Scooter notes & settings", "Record your own battery and range readings") {
            showSettings()
        })

        addSpace(content, 18)
        content.addView(section("ABOUT THIS BUILD"))
        addSpace(content, 8)
        val info = card()
        info.addView(label("Version 0.1.0", 14f, Color.WHITE))
        addSpace(info, 5)
        info.addView(label("This first build is a phone-side companion. It does not read live Ola telemetry, unlock features, or modify the scooter. Live vehicle integration needs a verified and supported data interface.", 12f, muted))
        content.addView(info)

        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))
        val footer = TextView(this).apply {
            text = "SIMPLE • PRIVATE • UNOFFICIAL"
            gravity = Gravity.CENTER; setTextColor(muted); textSize = 10f
            setPadding(0, dp(14), 0, 0)
        }
        root.addView(footer)
        setContentView(root)
    }

    private fun showSettings() {
        val box = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(dp(20), dp(10), dp(20), 0) }
        val batteryInput = EditText(this).apply { hint = "Battery percentage (0–100)"; inputType = 2; setTextColor(Color.WHITE); setHintTextColor(muted) }
        val rangeInput = EditText(this).apply { hint = "Estimated range in km"; inputType = 2; setTextColor(Color.WHITE); setHintTextColor(muted) }
        box.addView(batteryInput); box.addView(rangeInput)
        android.app.AlertDialog.Builder(this).setTitle("Update demo readings").setView(box)
            .setNegativeButton("Cancel", null).setPositiveButton("Save") { _, _ ->
                val b = batteryInput.text.toString().toIntOrNull()
                val r = rangeInput.text.toString().toIntOrNull()
                if (b != null && b in 0..100) batteryText.text = "$b%"
                if (r != null && r >= 0) rangeText.text = "$r km"
            }.show()
    }

    private fun launch(intent: Intent) { try { startActivity(intent) } catch (_: Exception) { Toast.makeText(this, "App unavailable", Toast.LENGTH_SHORT).show() } }
    private fun card() = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(dp(17), dp(17), dp(17), dp(17)); background = android.graphics.drawable.GradientDrawable().apply { setColor(panel); cornerRadius = dp(18).toFloat() } }
    private fun label(s: String, size: Float, color: Int) = TextView(this).apply { text = s; textSize = size; setTextColor(color) }
    private fun value(s: String) = TextView(this).apply { text = s; textSize = 27f; setTextColor(Color.WHITE); setTypeface(null, 1); setPadding(0, dp(4), 0, 0) }
    private fun section(s: String) = TextView(this).apply { text = s; textSize = 11f; setTextColor(accent); setTypeface(null, 1) }
    private fun addSpace(parent: LinearLayout, h: Int) { parent.addView(View(this), LinearLayout.LayoutParams(1, dp(h))) }
    private fun actionButton(title: String, subtitle: String, action: () -> Unit) = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL; setPadding(dp(16), dp(14), dp(16), dp(14))
        background = android.graphics.drawable.GradientDrawable().apply { setColor(panel); cornerRadius = dp(14).toFloat() }
        addView(TextView(this@MainActivity).apply { text = title; textSize = 15f; setTextColor(Color.WHITE); setTypeface(null, 1) })
        addView(TextView(this@MainActivity).apply { text = subtitle; textSize = 11f; setTextColor(muted); setPadding(0, dp(4), 0, 0) })
        isClickable = true; isFocusable = true; setOnClickListener { action() }
    }
    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()
}
