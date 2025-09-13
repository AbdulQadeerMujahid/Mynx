package com.netflixclone;

import androidx.appcompat.app.AppCompatActivity;
import androidx.media3.common.MediaItem;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.PlayerView;

import android.os.Bundle;

public class StreamBeekeeper extends AppCompatActivity {
    ExoPlayer player;
    String videoURL = "https://video.blender.org/download/videos/26b6d3f5-235c-4718-ae7d-8bacebb4c7cc-480.mp4";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stream_beekeeper);
        PlayerView playerView = findViewById(R.id.exo);
        player = new ExoPlayer.Builder(StreamBeekeeper.this).build();
        playerView.setPlayer(player);
        MediaItem mediaItem = MediaItem.fromUri(videoURL);
        player.setMediaItem(mediaItem);
        player.prepare();
        player.setPlayWhenReady(true);
    }

    @Override
    protected void onStop() {
        super.onStop();
        player.setPlayWhenReady(false);
        player.release();
        player = null;
    }
}