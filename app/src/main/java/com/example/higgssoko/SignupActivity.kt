package com.example.higgssoko

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class SignupActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signup)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        fetch the four edit text and 1 button
        val username =findViewById<EditText>(R.id.username)
        val email = findViewById<EditText>(R.id.email)
        val phone =findViewById<EditText>(R.id.phone)
        val password = findViewById<EditText>(R.id.password)
        val signupbutton =findViewById<Button>(R.id.signup)

//        set onclicker listener
        signupbutton.setOnClickListener {
//        define your api
            val api ="http://georginahhiggs.alwaysdata.net/api/signup"

//            craete an empty envelope to store users input
            val data = RequestParams()
//            insert the details
            data.put("username",username.text.toString())
            data.put("email",email.text.toString())
            data.put("phone",phone.text.toString())
            data.put("password",password.text.toString())

//            import the api helper
            val helper = ApiHelper(applicationContext)

//            access the function post log in
            helper.post(api,data)
        }
    }
}