package inocencia.example.englishforbeginners;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast; // Pastikan ini diimpor

import androidx.appcompat.app.AppCompatActivity;

public class quizz extends AppCompatActivity {

    TextView txtScore, txtWrong;
    Button btnFinish, btnNext;

    // Anda bisa menyesuaikan nilai ini sesuai dengan kriteria "skor tinggi" Anda.
    // Misalnya, jika total soal untuk satu sesi adalah 5, dan Anda ingin 4 benar untuk piala, atur ke 4.
    // Jika total soal untuk semua sesi adalah 10, dan Anda ingin 7 benar untuk piala, atur ke 7.
    // Sesuaikan ambang batas ini dengan total soal yang akan dinilai untuk keputusan akhir.
    private static final int SKOR_TINGGI_AMBANG_BATAS = 5; // Contoh: jika skor benar >= 7 dari total semua sesi

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quizz);

        txtScore = findViewById(R.id.txt_score);
        txtWrong = findViewById(R.id.txt_wrong);
        btnFinish = findViewById(R.id.btn_finish);
        btnNext = findViewById(R.id.btn_next);

        Intent intent = getIntent();
        int correct = intent.getIntExtra("correct", 0);
        int total = intent.getIntExtra("total", 0);
        int session = intent.getIntExtra("session", 1);

        txtScore.setText("Good: " + correct);
        txtWrong.setText("Wrong: " + (total - correct));

        btnFinish.setOnClickListener(v -> finish());

        btnNext.setOnClickListener(v -> {
            // Logica ba sesaun tuir mai
            if (session < 2) {
                // kontinua sesaun tuir mai
                Intent intent1 = new Intent(quizz.this, quiz.class);
                intent1.putExtra("session", session + 1);
                intent1.putExtra("score", correct);
                startActivity(intent1);
                finish();
            } else {
                // sesaun hotu hili nia atu ba page >>>
                Toast.makeText(this, "Kuiz hotu tiha ona Valor iku Mak!", Toast.LENGTH_LONG).show();

                if (correct >= SKOR_TINGGI_AMBANG_BATAS) {
                    // congratulations
                    Intent intentPiala = new Intent(quizz.this, los.class);
                    intentPiala.putExtra("final_score", correct);
                    intentPiala.putExtra("total_questions", total); // Anda mungkin ingin meneruskan total soal global di sini
                    startActivity(intentPiala);
                } else {
                    // Skor tun
                    Intent intentSedih = new Intent(quizz.this, sala.class);
                    intentSedih.putExtra("final_score", (correct));
                    intentSedih.putExtra("total_questions", total); // Anda mungkin ingin meneruskan total soal global di sini
                    startActivity(intentSedih);
                }
                finish(); // taka kuis
            }
        });
    }
}