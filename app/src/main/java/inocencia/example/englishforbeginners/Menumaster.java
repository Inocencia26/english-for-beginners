package inocencia.example.englishforbeginners;


import android.content.Intent;
import android.os.Bundle;


import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

public class Menumaster extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menumaster);

        LinearLayout abcLayout = findViewById(R.id.alphabeticLayout);
        LinearLayout numberLayout = findViewById(R.id.numberLayout);
        LinearLayout humanBodyLayout = findViewById(R.id.humanBodyLayout);
        LinearLayout familyLayout = findViewById(R.id.familyLayout);
        LinearLayout schoolLayout = findViewById(R.id.schoolLayout);
        LinearLayout animalsLayout = findViewById(R.id.animalsLayout);
        LinearLayout quizLayout = findViewById(R.id.quizLayout);

        abcLayout.setOnClickListener(v -> {
            // Navigate to MenuMaster Activity
            Intent intent = new Intent(Menumaster.this, alphabetic.class);
            startActivity(intent);
        });
        numberLayout.setOnClickListener(v -> {
            // Navigate to MenuMaster Activity
            Intent intent = new Intent(Menumaster.this, number.class);
            startActivity(intent);
        });
        humanBodyLayout.setOnClickListener(v -> {
            // Navigate to MenuMaster Activity
            Intent intent = new Intent(Menumaster.this, body.class);
            startActivity(intent);
        });
        familyLayout.setOnClickListener(v -> {
            // Navigate to MenuMaster Activity
            Intent intent = new Intent(Menumaster.this, family.class);
            startActivity(intent);
        });
        schoolLayout.setOnClickListener(v -> {
            // Navigate to MenuMaster Activity
            Intent intent = new Intent(Menumaster.this, school.class);
            startActivity(intent);
        });
        animalsLayout.setOnClickListener(v -> {
            // Navigate to MenuMaster Activity
            Intent intent = new Intent(Menumaster.this, animals.class);
            startActivity(intent);
        });
        quizLayout.setOnClickListener(v -> {
            // Navigate to MenuMaster Activity
            Intent intent = new Intent(Menumaster.this, quiz.class);
            startActivity(intent);
        });
    }
}