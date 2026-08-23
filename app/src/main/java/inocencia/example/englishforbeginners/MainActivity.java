package inocencia.example.englishforbeginners;



import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Find the button by ID
        Button btnGetStart = findViewById(R.id.get_start_button);

        // Set click listener
        btnGetStart.setOnClickListener(v -> {
            // Navigate to MenuMaster Activity
            Intent intent = new Intent(MainActivity.this, Menumaster.class);
            startActivity(intent);
        });
    }
}
