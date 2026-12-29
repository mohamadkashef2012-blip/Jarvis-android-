package com.jarvis.assistant;

import android.app.*;
import android.os.*;
import android.speech.tts.TextToSpeech;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;
import java.util.Locale;
import java.text.SimpleDateFormat;
import java.util.Date;

public class MainActivity extends Activity {

    TextToSpeech jarvis;
    TextView clock;
    TextView status;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(Color.rgb(5, 12, 25));
        getWindow().setNavigationBarColor(Color.rgb(5, 12, 25));

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(1);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(25, 30, 25, 30);
        layout.setBackgroundColor(Color.rgb(5, 12, 25));

        TextView title = new TextView(this);
        title.setText("J.A.R.V.I.S");
        title.setTextSize(34);
        title.setTextColor(Color.CYAN);
        title.setGravity(Gravity.CENTER);

        clock = new TextView(this);
        clock.setTextSize(48);
        clock.setTextColor(Color.WHITE);
        clock.setGravity(Gravity.CENTER);

        status = new TextView(this);
        status.setText("SYSTEM STARTING...");
        status.setTextColor(Color.CYAN);
        status.setTextSize(15);
        status.setGravity(Gravity.CENTER);

        Button speak = new Button(this);
        speak.setText("MIT JARVIS SPRECHEN");

        Button time = new Button(this);
        time.setText("WIE SPÄT IST ES?");

        Button reminder = new Button(this);
        reminder.setText("ERINNERUNG");

        layout.addView(title);
        layout.addView(clock);
        layout.addView(status);
        layout.addView(speak);
        layout.addView(time);
        layout.addView(reminder);

        setContentView(layout);

        jarvis = new TextToSpeech(this, result -> {
            if (result == TextToSpeech.SUCCESS) {
                jarvis.setLanguage(Locale.GERMANY);
                jarvis.setPitch(0.85f);
                jarvis.setSpeechRate(0.9f);
                status.setText("JARVIS ONLINE");
                say("Guten Tag. JARVIS ist bereit.");
            }
        });

        speak.setOnClickListener(v ->
            say("Hallo. Wie kann ich Ihnen helfen?")
        );

        time.setOnClickListener(v -> {
            String current = new SimpleDateFormat(
                "HH:mm", Locale.GERMANY
            ).format(new Date());

            say("Es ist " + current + " Uhr.");
        });

        reminder.setOnClickListener(v ->
            say("Die Erinnerungsfunktion wird vorbereitet.")
        );

        updateClock();
    }

    void say(String text) {
        if (jarvis != null) {
            jarvis.speak(
                text,
                TextToSpeech.QUEUE_FLUSH,
                null,
                "JARVIS"
            );
        }
    }

    void updateClock() {
        clock.setText(new SimpleDateFormat(
            "HH:mm:ss", Locale.GERMANY
        ).format(new Date()));

        clock.postDelayed(this::updateClock, 1000);
    }

    @Override
    protected void onDestroy() {
        if (jarvis != null) {
            jarvis.stop();
            jarvis.shutdown();
        }
        super.onDestroy();
    }
}
