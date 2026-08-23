package inocencia.example.englishforbeginners;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class los extends AppCompatActivity {

    ImageView trophyImageView;
    TextView congratulationsTextView;
    TextView finalScoreTextView;
    Button backToHomeButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_los);

        trophyImageView = findViewById(R.id.trophy_image_view);
        congratulationsTextView = findViewById(R.id.congratulations_text_view);
        finalScoreTextView = findViewById(R.id.final_score_text_view);
        backToHomeButton = findViewById(R.id.back_to_home_button);


        Intent intent = getIntent();
        int finalScore = intent.getIntExtra("final_score", 0);
        int totalQuestions = intent.getIntExtra("total_questions", 0);


        finalScoreTextView.setText("your Score : " + finalScore + "/" + totalQuestions);

        backToHomeButton.setOnClickListener(v -> {
            // Ganti MainActivity.class dengan Activity awal aplikasi Anda
            Intent homeIntent = new Intent(los.this, Menumaster.class);
            homeIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(homeIntent);
            finish();
        });
    }
}
