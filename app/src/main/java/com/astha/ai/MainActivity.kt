
package com.astha.ai

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(20, 30, 20, 20)
        layout.setBackgroundColor(Color.BLACK)

        val title = TextView(this)
        title.text = "Astha AI"
        title.textSize = 28f
        title.setTextColor(Color.WHITE)
        title.gravity = Gravity.CENTER

        val chat = TextView(this)
        chat.text = "Welcome to Astha AI!\nHow can I help you?"
        chat.textSize = 18f
        chat.setTextColor(Color.WHITE)
        chat.setPadding(10, 30, 10, 30)

        val input = EditText(this)
        input.hint = "Ask anything..."
        input.setTextColor(Color.WHITE)
        input.setHintTextColor(Color.GRAY)

        val send = Button(this)
        send.text = "Send"

        send.setOnClickListener {
            val message = input.text.toString()
            if (message.isNotBlank()) {
                chat.text = "You: $message\n\nAI connection will be added next."
                input.text.clear()
            }
        }

        layout.addView(title)
        layout.addView(chat)
        layout.addView(input)
        layout.addView(send)

        setContentView(layout)
    }
}
