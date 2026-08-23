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

public class alphabetic extends AppCompatActivity implements TextToSpeech.OnInitListener, View.OnClickListener {

    private TextToSpeech mTTS;
    private static final String TAG = "TTS";

//    deklara image no text
    private ImageView gA, gB, gC, gD, gE, gF, gG, gH, gI, gJ, gK, gL, gM, gN, gO, gP, gQ, gR, gS, gT, gU, gV, gW, gX, gY, gZ ;
    private TextView teksA, teksB, teksC, teksD, teksE, teksF, teksG, teksH, teksI, teksJ, teksK, teksL, teksM, teksN, teksO,
            teksP, teksQ, teksR, teksS, teksT, teksU, teksV, teksW, teksX,teksY, teksZ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alphabetic);

        // Inisialisasi TextToSpeech
        mTTS = new TextToSpeech(this, this);

        // Inisialisasi ImageView
        gA = findViewById(R.id.ag);
        gB = findViewById(R.id.bg);
        gC = findViewById(R.id.cg);
        gD = findViewById(R.id.dg);
        gE = findViewById(R.id.eg);
        gF = findViewById(R.id.fg);
        gG = findViewById(R.id.gg);
        gH = findViewById(R.id.hg);
        gI = findViewById(R.id.ig);
        gJ = findViewById(R.id.jg);
        gK = findViewById(R.id.kg);
        gL = findViewById(R.id.lg);
        gM = findViewById(R.id.mg);
        gN = findViewById(R.id.ng);
        gO = findViewById(R.id.og);
        gP = findViewById(R.id.pg);
        gQ = findViewById(R.id.qg);
        gR = findViewById(R.id.rg);
        gS = findViewById(R.id.sg);
        gT = findViewById(R.id.tg);
        gU = findViewById(R.id.ug);
        gV = findViewById(R.id.vg);
        gW = findViewById(R.id.wg);
        gX = findViewById(R.id.xg);
        gY = findViewById(R.id.yg);
        gZ = findViewById(R.id.zg);


        // Inisialisaun TextView
        teksA = findViewById(R.id.at);
        teksB = findViewById(R.id.bt);
        teksC = findViewById(R.id.ct);
        teksD = findViewById(R.id.dt);
        teksE = findViewById(R.id.et);
        teksF = findViewById(R.id.ft);
        teksG = findViewById(R.id.gi);
        teksH = findViewById(R.id.hi);
        teksI = findViewById(R.id.it);
        teksJ = findViewById(R.id.jt);
        teksK = findViewById(R.id.kt);
        teksL = findViewById(R.id.lt);

        teksM = findViewById(R.id.mt);
        teksN = findViewById(R.id.nt);
        teksO = findViewById(R.id.ot);
        teksP = findViewById(R.id.pt);
        teksQ = findViewById(R.id.qt);
        teksR = findViewById(R.id.rt);
        teksS = findViewById(R.id.st);
        teksT = findViewById(R.id.tt);
        teksU = findViewById(R.id.ut);
        teksV = findViewById(R.id.vt);
        teksW = findViewById(R.id.wt);
        teksX = findViewById(R.id.xt);
        teksY = findViewById(R.id.yt);
        teksZ = findViewById(R.id.zt);


        // Set OnClickListener ba kada ImageView
        gA.setOnClickListener(this);
        gB.setOnClickListener(this);
        gC.setOnClickListener(this);
        gD.setOnClickListener(this);
        gE.setOnClickListener(this);
        gF.setOnClickListener(this);
        gG.setOnClickListener(this);
        gH.setOnClickListener(this);
        gI.setOnClickListener(this);
        gJ.setOnClickListener(this);
        gK.setOnClickListener(this);
        gL.setOnClickListener(this);
        gM.setOnClickListener(this);
        gN.setOnClickListener(this);
        gO.setOnClickListener(this);
        gP.setOnClickListener(this);
        gQ.setOnClickListener(this);
        gR.setOnClickListener(this);
        gS.setOnClickListener(this);
        gT.setOnClickListener(this);
        gU.setOnClickListener(this);
        gV.setOnClickListener(this);
        gW.setOnClickListener(this);
        gX.setOnClickListener(this);
        gY.setOnClickListener(this);
        gZ.setOnClickListener(this);
    }

    @Override
    public void onInit(int status) {
        if (status == TextToSpeech.SUCCESS) {
            int result = mTTS.setLanguage(Locale.getDefault()); // ou Locale.US, Locale.UK, dll.

            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                Log.e(TAG, "Lingua la apropiadu ou data lakon.");
                Toast.makeText(this, "Linngua la suporta.", Toast.LENGTH_SHORT).show();
            } else {
                // TTS prontu uza
            }
        } else {
            Log.e(TAG, "Inisialisasi TTS lalos.");
            Toast.makeText(this, "instalasaun invalidu TTS.", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onClick(View v) {
        String textToSpeak = "";


//        identifikaimagen ne'ebe ita klik sei le tuir text iha ninia okos
        if (v.getId() == R.id.ag) {
            textToSpeak = teksA.getText().toString();
        } else if (v.getId() == R.id.bg) {
            textToSpeak = teksB.getText().toString();
        } else if (v.getId() == R.id.cg) {
            textToSpeak = teksC.getText().toString();
        } else if (v.getId() == R.id.dg) {
            textToSpeak = teksD.getText().toString();
        } else if (v.getId() == R.id.eg) {
            textToSpeak = teksE.getText().toString();
        } else if (v.getId() == R.id.fg) {
            textToSpeak = teksF.getText().toString();
        } else if (v.getId() == R.id.gg) {
            textToSpeak = teksG.getText().toString();
        } else if (v.getId() == R.id.hg) {
            textToSpeak = teksH.getText().toString();
        } else if (v.getId() == R.id.ig) {
            textToSpeak = teksI.getText().toString();
        } else if (v.getId() == R.id.jg) {
            textToSpeak = teksJ.getText().toString();
        } else if (v.getId() == R.id.kg) {
            textToSpeak = teksK.getText().toString();
        } else if (v.getId() == R.id.lg) {
            textToSpeak = teksL.getText().toString();
        }

        else if (v.getId() == R.id.mg) {
            textToSpeak = teksM.getText().toString();
        } else if (v.getId() == R.id.ng) {
            textToSpeak = teksN.getText().toString();
        } else if (v.getId() == R.id.og) {
            textToSpeak = teksO.getText().toString();
        } else if (v.getId() == R.id.pg) {
            textToSpeak = teksP.getText().toString();
        } else if (v.getId() == R.id.qg) {
            textToSpeak = teksQ.getText().toString();
        } else if (v.getId() == R.id.rg) {
            textToSpeak = teksR.getText().toString();
        } else if (v.getId() == R.id.sg) {
            textToSpeak = teksS.getText().toString();
        } else if (v.getId() == R.id.tg) {
            textToSpeak = teksT.getText().toString();
        } else if (v.getId() == R.id.ug) {
            textToSpeak = teksU.getText().toString();
        } else if (v.getId() == R.id.vg) {
            textToSpeak = teksV.getText().toString();
        } else if (v.getId() == R.id.wg) {
            textToSpeak = teksW.getText().toString();
        } else if (v.getId() == R.id.xg) {
            textToSpeak = teksX.getText().toString();
        } else if (v.getId() == R.id.yg) {
            textToSpeak = teksY.getText().toString();
        } else if (v.getId() == R.id.zg) {
            textToSpeak = teksZ.getText().toString();
        }

//        le testu karik mamuk no TTS intala tiha ona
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
