package com.example.kotlinandroidapp

import android.app.ProgressDialog.show
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.webkit.WebView
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        //setContentView(R.layout.activity_main)
        /*ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }*/

        setContentView(R.layout.hw1_01)
        findViewById<Button>(R.id.createRgbButton).setOnClickListener {
            val redChannel=findViewById<EditText>(R.id.RedChannel).text.toString()
            val greenChannel=findViewById<EditText>(R.id.GreenChannel).text.toString()
            val blueChannel=findViewById<EditText>(R.id.BlueChannel).text.toString()
            if(redChannel.isNotEmpty() && greenChannel.isNotEmpty() && blueChannel.isNotEmpty()){
                if(redChannel.length==2 && greenChannel.length==2 && blueChannel.length==2){
                    findViewById<LinearLayout>(R.id.hw1_01_layout).setBackgroundColor(Color.parseColor("#"+redChannel+greenChannel+blueChannel))
                }else{
                    Toast.makeText(this,R.string.please_enter_rgb,Toast.LENGTH_LONG).apply {
                        setGravity(Gravity.CENTER,0,0)
                        show()
                    }
                }
            }else{
                Toast.makeText(this,R.string.please_enter_rgb,Toast.LENGTH_LONG).apply {
                    setGravity(Gravity.CENTER,0,0)
                    show()
                }
            }
        }

        /*

        실습 1.05: 커스텀 인사말 표시를 위한 대화형 UI 요소 추가

        setContentView(R.layout.activity_main)
        findViewById<Button>(R.id.enter_button)?.setOnClickListener {
            //인사말 표시 텍스트 가져오기
            val greetingDisplay = findViewById<TextView>(R.id.greeting_display)
            //이름 TextInputEditText 값 가져오기
            val firstName = findViewById<TextInputEditText>(R.id.first_name)?.text.toString().trim()
            //성 TextInputEditText 값 가져오기
            val lastName = findViewById<TextInputEditText>(R.id.last_name)?.text.toString().trim()
            //이름이 비어있지 않은지 확인하고자 9단계에서 이 위치 아래에 코드를 추가한다.
            if(firstName.isNotEmpty() && lastName.isNotEmpty()) {
                val nameToDisplay = firstName.plus(" ").plus(lastName)
                //코틀린의 문자열 템플릿을 사용해 이름 표시
                greetingDisplay?.text = " ${getString(R.string.welcome_to_the_app)} ${nameToDisplay}"
            }else{
                Toast.makeText(this, getString(R.string.please_enter_a_name),Toast.LENGTH_LONG).apply {
                    setGravity(Gravity.CENTER,0,0)
                    show()
                }
            }
        }
        */

        /*val webView = WebView(this)
        webView.settings.javaScriptEnabled = true
        setContentView(webView)
        webView.loadUrl("https://www.google.com")*/
    }
}