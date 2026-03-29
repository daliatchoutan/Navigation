import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.dreamapp.R

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.login)

        val username = findViewById<EditText>(R.id.username)
        val loginBtn = findViewById<Button>(R.id.LoginBtn)
        val goSignup = findViewById<TextView>(R.id.signupLink)

        loginBtn.setOnClickListener {
            val name = username.text.toString()

            val intent = Intent(this, HomeActivity::class.java)
            intent.putExtra("USERNAME", name)
            startActivity(intent)
        }

        goSignup.setOnClickListener {
            startActivity(Intent(this, SignupActivity::class.java))
        }
    }
}
