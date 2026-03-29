import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.example.dreamapp.R

class SignupActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.signup)

        val nameInput = findViewById<EditText>(R.id.nameInput)
        val signupBtn = findViewById<Button>(R.id.signupBtn)

        signupBtn.setOnClickListener {
            val name = nameInput.text.toString()

            val intent = Intent(this, HomeActivity::class.java)
            intent.putExtra("USERNAME", name)
            startActivity(intent)
        }
    }
}
