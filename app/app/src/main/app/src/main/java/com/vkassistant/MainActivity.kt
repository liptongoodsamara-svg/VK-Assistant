package com.vkassistant

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.provider.Settings
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
        }

        val title = TextView(this).apply {
            text = "VK Assistant"
            textSize = 26f
            gravity = Gravity.CENTER
        }

        val description = TextView(this).apply {
            text = "Помощник для работы с ВКонтакте"
            textSize = 16f
            gravity = Gravity.CENTER
        }

        val command = EditText(this).apply {
            hint = "Напиши, что нужно сделать"
            minLines = 3
            gravity = Gravity.TOP
        }

        val status = TextView(this).apply {
            text = "Сначала включи специальное разрешение для помощника."
            textSize = 14f
        }

        val settingsButton = Button(this).apply {
            text = "Открыть настройки специальных возможностей"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
            }
        }

        layout.addView(title)
        layout.addView(description)
        layout.addView(
            command,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )
        layout.addView(status)
        layout.addView(settingsButton)

        setContentView(layout)
    }
}
