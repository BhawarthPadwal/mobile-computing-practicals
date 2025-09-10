package com.example.prac1_and_prac2;

import android.os.Bundle;
import android.widget.MediaController;
import android.widget.VideoView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity17 extends AppCompatActivity {

    VideoView videoid;
    MediaController mediaController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main17);
        videoid = findViewById(R.id.videoView1);
        mediaController = new MediaController(this);

        // Set the video path from the raw resource folder
        videoid.setVideoPath("android.resource://" + getPackageName() + "/" + R.raw.video2);
        mediaController.setAnchorView(videoid);
        videoid.setMediaController(mediaController);
        videoid.start();
    }
}

