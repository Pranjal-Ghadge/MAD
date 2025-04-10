package com.example.indianculturetraditions;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Festival Image Click Listeners
        ImageView diwali = findViewById(R.id.diwali);
        ImageView holi = findViewById(R.id.holi);
        ImageView navratri = findViewById(R.id.navratri);
        ImageView eid = findViewById(R.id.eid);
        ImageView christmas = findViewById(R.id.christmas);
        ImageView pongal = findViewById(R.id.pongal);

        diwali.setOnClickListener(view -> playFestivalAudio(R.raw.diwali));
        holi.setOnClickListener(view -> playFestivalAudio(R.raw.holi));
        navratri.setOnClickListener(view -> playFestivalAudio(R.raw.navratri));
        eid.setOnClickListener(view -> playFestivalAudio(R.raw.eid));
        christmas.setOnClickListener(view -> playFestivalAudio(R.raw.christmas));
        pongal.setOnClickListener(view -> playFestivalAudio(R.raw.pongal));
    }

    private void playFestivalAudio(int audioResId) {
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        mediaPlayer = MediaPlayer.create(this, audioResId);
        mediaPlayer.start();
    }

    @Override
    protected void onDestroy() {
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        super.onDestroy();
    }
}
