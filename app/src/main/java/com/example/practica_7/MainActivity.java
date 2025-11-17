package com.example.practica_7;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    MediaPlayer mediaPlayer;
    SeekBar seekBar;
    Handler handler = new Handler();
    TextView currentTime, totalTime, tNombreCancion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Mi Reproductor");

        Button playButton = findViewById(R.id.plButton);
        Button pauseButton = findViewById(R.id.paButton);
        Button bSonido1 = findViewById(R.id.bSonido1);
        Button bSonido2 = findViewById(R.id.bSonido2);
        Button bSonido3 = findViewById(R.id.bSonido3);
        Button bSonido4 = findViewById(R.id.bSonido4);
        seekBar = findViewById(R.id.seekBar2);
        currentTime = findViewById(R.id.textView);
        totalTime = findViewById(R.id.textView2);


        mediaPlayer = MediaPlayer.create(this, R.raw.monstruo);
        seekBar.setMax(mediaPlayer.getDuration());
        totalTime.setText(formatTime(mediaPlayer.getDuration()));

        String nombre = getResources().getResourceEntryName(R.raw.monstruo);
        tNombreCancion = findViewById(R.id.tNombreCancion);
        tNombreCancion.setText(nombre);
        playButton.setOnClickListener(v -> {
            mediaPlayer.start();
            updateSeekBar();
        });
        bSonido1.setOnClickListener(v ->{
            MediaPlayer.create(this, R.raw.encendercoche);
        });
        bSonido2.setOnClickListener(v ->{
            MediaPlayer.create(this, R.raw.sonidocoche);
        });
        bSonido3.setOnClickListener(v ->{
            MediaPlayer.create(this, R.raw.cocheahogado);
        });
        bSonido4.setOnClickListener(v ->{
            MediaPlayer.create(this, R.raw.sonidococheacelerar);
        });



        pauseButton.setOnClickListener(v -> mediaPlayer.pause());


        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser) {
                    mediaPlayer.seekTo(progress);
                }
                currentTime.setText(formatTime(progress));
            }

            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });
    }


    private void updateSeekBar() {
        seekBar.setProgress(mediaPlayer.getCurrentPosition());
        if (mediaPlayer.isPlaying()) {
            handler.postDelayed(this::updateSeekBar, 500);
        }
    }


    private String formatTime(int ms) {
        int sec = ms / 1000;
        int min = sec / 60;
        sec = sec % 60;
        return String.format("%02d:%02d", min, sec);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}
