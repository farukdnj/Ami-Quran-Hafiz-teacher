
package com.farukdnj.amiquranhafizteacher

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Button

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(30, 40, 30, 40)
            setBackgroundColor(Color.rgb(245, 248, 242))
        }

        val title = TextView(this).apply {
            text = "আল-কুরআন হিফজ শিক্ষক"
            textSize = 27f
            setTextColor(Color.rgb(20, 100, 65))
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "\nআপনার ব্যক্তিগত AI কুরআন শিক্ষক\n\n"
            textSize = 18f
            setTextColor(Color.DKGRAY)
            gravity = Gravity.CENTER
        }

        val studentButton = Button(this).apply {
            text = "শিক্ষার্থী মোড"
            textSize = 18f
        }

        val teacherButton = Button(this).apply {
            text = "শিক্ষক মোড"
            textSize = 18f
        }

        val practiceButton = Button(this).apply {
            text = "তিলাওয়াত অনুশীলন"
            textSize = 18f
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(studentButton)
        layout.addView(teacherButton)
        layout.addView(practiceButton)

        setContentView(layout)
    }
}
