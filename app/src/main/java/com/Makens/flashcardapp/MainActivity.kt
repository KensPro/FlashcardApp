package com.Makens.flashcardapp

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity()
{ override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // On relie les TextView du layout
        val question = findViewById<TextView>(R.id.flashcard_question)
        val answer = findViewById<TextView>(R.id.flashcard_answer)

        // Quand on clique sur la question → afficher la réponse
        question.setOnClickListener {
            question.visibility = View.INVISIBLE
            answer.visibility = View.VISIBLE
        }

        // Quand on clique sur la réponse → réafficher la question
        answer.setOnClickListener {
            answer.visibility = View.INVISIBLE
            question.visibility = View.VISIBLE
        }
    }
}
