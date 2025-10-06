    package com.example.miumg.petcare

    import android.content.Intent
    import android.os.Bundle
    import android.widget.Button
    import androidx.activity.enableEdgeToEdge
    import androidx.appcompat.app.AppCompatActivity
    import androidx.core.view.ViewCompat
    import androidx.core.view.WindowInsetsCompat

    class LoginAct : AppCompatActivity() {
        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            enableEdgeToEdge()
            setContentView(R.layout.activity_login)

            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.login)) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }

            val login = findViewById<Button>(R.id.btnLogin)

            login.setOnClickListener {
                val intent = Intent(this, MenuAct::class.java)
                startActivity(intent)
            }
        }
    }
