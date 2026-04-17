package com.tce.bustracker.activities;

import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.VideoView;
import android.widget.MediaController;
import androidx.appcompat.app.AppCompatActivity;
import com.tce.bustracker.R;

public class AboutUsActivity extends AppCompatActivity {

    private VideoView videoView;
    private MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about_us);

        // --- Video Setup ---
        videoView = findViewById(R.id.aboutVideoView);
        Button btnPlayVideo = findViewById(R.id.btnPlayVideo);

        // Use local resource R.raw.about_video
        try {
            Uri videoUri = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.about_video);
            videoView.setVideoURI(videoUri);
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        MediaController mediaController = new MediaController(this);
        mediaController.setAnchorView(videoView);
        videoView.setMediaController(mediaController);

        btnPlayVideo.setOnClickListener(v -> {
            if (!videoView.isPlaying()) {
                videoView.start();
                btnPlayVideo.setText("Pause Video");
            } else {
                videoView.pause();
                btnPlayVideo.setText("Play Video");
            }
        });

        // --- Audio Setup ---
        Button btnPlayAudio = findViewById(R.id.btnPlayAudio);
        Button btnPauseAudio = findViewById(R.id.btnPauseAudio);

        // Use local resource R.raw.about_audio
        try {
            mediaPlayer = MediaPlayer.create(this, R.raw.about_audio);
        } catch (Exception e) {
            e.printStackTrace();
        }

        btnPlayAudio.setOnClickListener(v -> {
            if (mediaPlayer != null && !mediaPlayer.isPlaying()) {
                mediaPlayer.start();
            }
        });

        btnPauseAudio.setOnClickListener(v -> {
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                mediaPlayer.pause();
            }
        });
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