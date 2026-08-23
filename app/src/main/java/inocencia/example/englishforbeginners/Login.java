
package inocencia.example.englishforbeginners;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Login extends AppCompatActivity {
    EditText username, password;
    Button Login;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        username = findViewById(R.id.Username);
        password = findViewById(R.id.Password);
        Login = (Button)findViewById(R.id.btn);

    }

    public void loginClick(View view) {
        if (username.getText().toString().equals("admin")&& password.getText().toString().equals("admmin")){
            Intent i = new Intent(Login.this,Menumaster.class);
          startActivity(i);

        }else{
            Toast.makeText(this, "Password ou Username lalos!", Toast.LENGTH_SHORT).show();
        }
    }

}