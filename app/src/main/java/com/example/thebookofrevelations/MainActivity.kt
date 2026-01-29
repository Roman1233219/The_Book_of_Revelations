package com.example.thebookofrevelations

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var btnShowVerse: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnShowVerse = findViewById(R.id.btn_show_verse)

        // Настройка обработчика нажатия кнопки
        btnShowVerse.setOnClickListener {
            showRandomVerseDialog()
        }

        // Альтернативно: длинное нажатие для особого изречения
        btnShowVerse.setOnLongClickListener {
            showSpecialVerseDialog()
            true
        }
    }

    /**
     * Показать случайное изречение в диалоговом окне
     */
    private fun showRandomVerseDialog() {
        val verse = SacredVerses.getRandomVerse()
        showVerseDialog(verse)
    }

    /**
     * Показать конкретное изречение (можно адаптировать для избранного)
     */
    private fun showSpecialVerseDialog() {
        // Например, всегда показывать стих 1.1.12 про "кинетическое воздействие"
        val specialVerse = SacredVerses.Verse(
            "Бытие Железа", 1, 12,
            "Любая поломка может быть починена кинетическим воздействием достаточной силы. " +
                    "Но превышающий меру да погубит деталь навеки."
        )
        showVerseDialog(specialVerse)
    }

    /**
     * Общая функция показа диалога с изречением
     */
    private fun showVerseDialog(verse: SacredVerses.Verse) {
        AlertDialog.Builder(this)
            .setTitle(SacredVerses.getVerseTitle(verse))
            .setMessage(SacredVerses.getFormattedVerse(verse))
            .setPositiveButton("Аминь") { dialog, _ ->
                dialog.dismiss()
                // Можно добавить действие после закрытия
                showToast("Мудрость принята!")
            }
            .setNegativeButton("Ещё") { dialog, _ ->
                dialog.dismiss()
                // Показать новое случайное изречение
                showRandomVerseDialog()
            }
            .setNeutralButton("Поделиться") { dialog, _ ->
                dialog.dismiss()
                shareVerse(verse)
            }
            .setCancelable(true) // Можно закрыть кнопкой Назад
            .create()
            .show()
    }

    /**
     * Поделиться изречением
     */
    private fun shareVerse(verse: SacredVerses.Verse) {
        val shareText = "${'$'}{SacredVerses.getFormattedVerse(verse)}"

"МудростьТехника"
        val intent = Intent().apply {
            action = Intent.ACTION_SEND
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, shareText)
        }
        startActivity(Intent.createChooser(intent, "Поделиться мудростью"))
    }

    /**
     * Вспомогательная функция для Toast
     */
    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
