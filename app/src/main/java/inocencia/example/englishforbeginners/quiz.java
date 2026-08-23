package inocencia.example.englishforbeginners;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class quiz extends AppCompatActivity {

    ImageView questionImage;
    TextView questionText;
    Button btnOption1, btnOption2, btnOption3;

    List<Question> allQuestions = new ArrayList<>();
    List<Question> currentQuestions = new ArrayList<>();

    int currentIndex = 0;
    int score = 0;
    int questionBatchSize = 5;
    int session = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        questionImage = findViewById(R.id.question_image);
        questionText = findViewById(R.id.question_text);
        btnOption1 = findViewById(R.id.option1);
        btnOption2 = findViewById(R.id.option2);
        btnOption3 = findViewById(R.id.option3);

        session = getIntent().getIntExtra("session", 1);
        score = getIntent().getIntExtra("score", 0);

        loadAllQuestions();
        startQuestionBatch(session);

        btnOption1.setOnClickListener(v -> checkAnswer(btnOption1.getText().toString()));
        btnOption2.setOnClickListener(v -> checkAnswer(btnOption2.getText().toString()));
        btnOption3.setOnClickListener(v -> checkAnswer(btnOption3.getText().toString()));
    }

    void loadAllQuestions() {
        allQuestions.add(new Question("ANIMALS", R.drawable.pai, "PORK", "COCK", "CUT", "PORK"));
        allQuestions.add(new Question("ANIMALS", R.drawable.pipi, "GOAT", "HORSE", "MONKEY", "GOAT"));
        allQuestions.add(new Question("HUMAN BODY", R.drawable.vahin, "TOOTH", "MOUTH", "NOSE", "TOOTH"));
        allQuestions.add(new Question("HUMAN BODY", R.drawable.vali, "FOOT", "EAR", "NOSE", "EAR"));
        allQuestions.add(new Question("ALPHABETIC", R.drawable.u, "B", "U", "C", "U"));
        allQuestions.add(new Question("FAMILY", R.drawable.maun, "UNCLE", "BROTHER", "AUNT", "BROTHER"));
        allQuestions.add(new Question("FAMILY", R.drawable.tia, "AUNT", "SISTER", "MOTHER", "AUNT"));
        allQuestions.add(new Question("SCHOOL", R.drawable.regua, "RULER", "PENCIL", "WORLD", "RULER"));
        allQuestions.add(new Question("ALPHABETIC", R.drawable.a, "D", "A", "E", "A"));
        allQuestions.add(new Question("NUMBER", R.drawable.a3, "ZERO", "TWO", "ONE", "TWO"));


        allQuestions.add(new Question("ANIMALS", R.drawable.buaya, "FISH", "CROCODILE", "HORSE", "CROCODILE"));
        allQuestions.add(new Question("ANIMALS", R.drawable.arapou, "GOAT", "HORSE", "BUFFALO", "BUFFALO"));
        allQuestions.add(new Question("HUMAN BODY", R.drawable.hand, "HAND", "MOUTH", "NOSE", "HAND"));
        allQuestions.add(new Question("HUMAN BODY", R.drawable.ia, "FOOT", "EAR", "NOSE", "FOOT"));
        allQuestions.add(new Question("ALPHABETIC", R.drawable.b, "B", "U", "C", "B"));
        allQuestions.add(new Question("FAMILY", R.drawable.avot, "UNCLE", "GRANDMOTHER", "AUNT", "GRANDMOTHER"));
        allQuestions.add(new Question("FAMILY", R.drawable.bin, "SISTER", "AUNT", "MOTHER", "SISTER"));
        allQuestions.add(new Question("SCHOOL", R.drawable.buku, "RULER", "BOOK", "WORLD", "BOOK"));
        allQuestions.add(new Question("ALPHABETIC", R.drawable.i, "D", "A", "I", "I"));
        allQuestions.add(new Question("NUMBER", R.drawable.a1, "ZERO", "TWO", "ONE", "ZERO"));

        Collections.shuffle(allQuestions);
    }

    void startQuestionBatch(int sessionNumber) {
        int start = (sessionNumber - 1) * questionBatchSize;
        int end = Math.min(start + questionBatchSize, allQuestions.size());
        currentQuestions = allQuestions.subList(start, end);
        currentIndex = 0;
        showQuestion();
    }

    void showQuestion() {
        if (currentIndex >= currentQuestions.size()) {
            Intent intent = new Intent(quiz.this, quizz.class);
            intent.putExtra("correct", score);
            intent.putExtra("total", session * questionBatchSize);
            intent.putExtra("session", session);
            startActivity(intent);
            finish();
            return;
        }

        Question q = currentQuestions.get(currentIndex);
        questionText.setText(q.question);
        questionImage.setImageResource(q.imageResId);
        btnOption1.setText(q.option1);
        btnOption2.setText(q.option2);
        btnOption3.setText(q.option3);
    }

    void checkAnswer(String selected) {
        Question q = currentQuestions.get(currentIndex);
        if (selected.equals(q.correctAnswer)) {
            score++;
        }
        currentIndex++;
        showQuestion();
    }
}
