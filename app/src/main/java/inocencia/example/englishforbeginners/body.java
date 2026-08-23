package inocencia.example.englishforbeginners;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Locale;

public class body extends AppCompatActivity implements TextToSpeech.OnInitListener, View.OnClickListener {

    private TextToSpeech mTTS;
    private static final String TAG = "TTS";

    // Deklara ImageView ba kada numeru
    private ImageView gambar0, gambar1, gambar2, gambar3, gambar4, gambar5, gambar6, gambar7;

    // Deklara TextView ba kada text
    private TextView teks0, teks1, teks2, teks3, teks4, teks5, teks6, teks7;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_body);

        // Inisialisa TextToSpeech
        mTTS = new TextToSpeech(this, this);

        // Inisialisa ImageView
        gambar0 = findViewById(R.id.ina);
        gambar1 = findViewById(R.id.o);
        gambar2 = findViewById(R.id.ipil);
        gambar3 = findViewById(R.id.vahin);
        gambar4 = findViewById(R.id.mini);
        gambar5 = findViewById(R.id.vali);
        gambar6 = findViewById(R.id.tana);
        gambar7 = findViewById(R.id.ia);


        // Inisialisa TextView
        teks0 = findViewById(R.id.inat);
        teks1 = findViewById(R.id.ot);
        teks2 = findViewById(R.id.ipilt);
        teks3 = findViewById(R.id.vahint);
        teks4 = findViewById(R.id.minit);
        teks5 = findViewById(R.id.valit);
        teks6 = findViewById(R.id.tanat);
        teks7 = findViewById(R.id.iat);


        // Set OnClickListener ba kada ImageView
        gambar0.setOnClickListener(this);
        gambar1.setOnClickListener(this);
        gambar2.setOnClickListener(this);
        gambar3.setOnClickListener(this);
        gambar4.setOnClickListener(this);
        gambar5.setOnClickListener(this);
        gambar6.setOnClickListener(this);
        gambar7.setOnClickListener(this);

    }

    @Override
    public void onInit(int status) {
        if (status == TextToSpeech.SUCCESS) {
            int result = mTTS.setLanguage(Locale.getDefault()); // ou Locale.US, Locale.UK, dll.

            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                Log.e(TAG, "lingua la apropriadu.");
                Toast.makeText(this, "TTS laiha.", Toast.LENGTH_SHORT).show();
            } else {
                // TTS prontu uza
            }
        } else {
            Log.e(TAG, "TTS lalos.");
            Toast.makeText(this, "instalasaun TTS ladiak.", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onClick(View v) {
        String textToSpeak = "";


//        image ida ne'ebe mak ita hli nia sei le textu nebe iha nia okos
        if (v.getId() == R.id.ina) {
            textToSpeak = teks0.getText().toString();
        } else if (v.getId() == R.id.o) {
            textToSpeak = teks1.getText().toString();
        } else if (v.getId() == R.id.ipil) {
            textToSpeak = teks2.getText().toString();
        } else if (v.getId() == R.id.vahin) {
            textToSpeak = teks3.getText().toString();
        } else if (v.getId() == R.id.mini) {
            textToSpeak = teks4.getText().toString();
        } else if (v.getId() == R.id.vali) {
            textToSpeak = teks5.getText().toString();
        } else if (v.getId() == R.id.tana) {
            textToSpeak = teks6.getText().toString();
        } else if (v.getId() == R.id.ia) {
            textToSpeak = teks7.getText().toString();
        }

//        le text karik la mamuk no TTS instala tiha ona
        if (!textToSpeak.isEmpty() && mTTS != null) {
            mTTS.speak(textToSpeak, TextToSpeech.QUEUE_FLUSH, null, null);
        }
    }

    @Override
    protected void onDestroy() {
        if (mTTS != null) {
            mTTS.stop();
            mTTS.shutdown();
        }
        super.onDestroy();
    }
}
