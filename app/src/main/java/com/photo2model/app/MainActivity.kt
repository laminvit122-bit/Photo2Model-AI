
package com.photo2model.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*
import android.content.Intent
import android.net.Uri

class MainActivity : Activity() {

    private val purple = Color.rgb(168, 85, 247)
    private var selectedImage: Uri? = null
    private lateinit var preview: TextView
    private lateinit var status: TextView

    private val picker =
        registerForActivityResult(
            androidx.activity.result.contract.ActivityResultContracts.GetContent()
        ) { uri ->
            if (uri != null) {
                selectedImage = uri
                preview.text = "Фотография загружена ✓"
                status.text = "Готово к генерации"
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 35, 24, 24)
            setBackgroundColor(Color.rgb(9, 9, 15))
        }

        fun text(value: String, size: Float, color: Int) =
            TextView(this).apply {
                text = value
                textSize = size
                setTextColor(color)
                gravity = Gravity.CENTER
            }

        fun button(value: String, action: () -> Unit) =
            Button(this).apply {
                text = value
                setTextColor(Color.WHITE)
                setBackgroundTintList(
                    android.content.res.ColorStateList.valueOf(purple)
                )
                setOnClickListener { action() }
            }

        val title = text("PHOTO2MODEL AI", 27f, Color.WHITE)
        root.addView(title)

        root.addView(
            text("AI 3D GENERATOR", 12f, purple)
        )

        preview = text(
            "3D PREVIEW\n\nЗдесь появится твоя модель",
            19f,
            Color.LTGRAY
        )

        preview.gravity = Gravity.CENTER

        root.addView(
            preview,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                300
            ).apply {
                topMargin = 35
                bottomMargin = 25
            }
        )

        root.addView(
            button("＋ Загрузить фотографию") {
                picker.launch("image/*")
            }
        )

        root.addView(
            button("✦ Generate 3D") {
                if (selectedImage == null) {
                    status.text = "Сначала загрузи фотографию"
                } else {
                    status.text =
                        "Облачный генератор ещё не подключён"
                }
            }
        )

        root.addView(
            button("Сохранить GLB") {
                status.text = "Сначала необходимо сгенерировать модель"
            }
        )

        status = text("Ожидание фотографии", 14f, purple)

        root.addView(
            status,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                70
            )
        )

        root.addView(
            text(
                "Photo2Model AI • Personal Edition",
                11f,
                Color.GRAY
            )
        )

        setContentView(root)
    }
}
