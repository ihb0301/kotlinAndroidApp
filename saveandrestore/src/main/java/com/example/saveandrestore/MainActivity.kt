package com.example.saveandrestore

import android.content.Context
import android.os.Bundle
import android.util.Log
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.internal.ViewUtils.hideKeyboard
import java.util.UUID

class MainActivity : AppCompatActivity() {
    private val discountButton: Button get() = findViewById(R.id.discount_button)
    private val firstName: EditText get() = findViewById(R.id.first_name)
    private val lastName: EditText get() = findViewById(R.id.last_name)
    private val email: EditText get() = findViewById(R.id.email)
    private val discountCodeConfirmation: TextView get() = findViewById(R.id.discount_code_information)
    private val discountCode: TextView get() = findViewById(R.id.discount_code)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        Log.d(TAG, "onCreate")
        //여기서 Button의 onClick 이벤트를 처리한다.
        discountButton.setOnClickListener {
            val firstName = firstName.text.toString().trim()
            val lastName = lastName.text.toString().trim()
            val email = email.text.toString()
            if (firstName.isEmpty() || lastName.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, getString(R.string.add_text_validation),Toast.LENGTH_LONG).show()
            }else{
                val fullName = firstName.plus(" ").plus(lastName)
                discountCodeConfirmation.text = getString(R.string.discount_code_confirmation, fullName)
                //할인 코드를 생성한다.
                discountCode.text = UUID.randomUUID().toString().take(8).uppercase()
                hideKeyboard()
            }
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun hideKeyboard() {
        if (currentFocus != null) {
            val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.hideSoftInputFromWindow(currentFocus?.windowToken, 0)
        }
    }
    companion object {
        private const val TAG = "MainActivity"
        private const val DISCOUNT_CONFIRMATION_MESSAGE = "DISCOUNT_CONFIRMATION_MESSAGE"
        private const val DISCOUNT_CODE = "DISCOUNT_CODE"
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)
        Log.d(TAG, "onRestoreInstanceState")
        //할인 코드를 가져온다. 설정돼 있지 않은 경우 빈 문자열을 가져온다.
        discountCode.text = savedInstanceState.getString(DISCOUNT_CODE,"")
        //할인 코드 확인 메시지를 가져온다. 설정돼 있지 않은 경우 빈 문자열을 가져온다.
        discountCodeConfirmation.text = savedInstanceState.getString(DISCOUNT_CONFIRMATION_MESSAGE,"")
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        Log.d(TAG, "onSaveInstanceState")
        outState.putString(DISCOUNT_CODE, discountCode.text.toString())
        outState.putString(DISCOUNT_CONFIRMATION_MESSAGE,discountCodeConfirmation.text.toString())
    }
}