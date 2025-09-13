package com.netflixclone.Activity;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.media.session.MediaController;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.VideoView;

import com.android.volley.RequestQueue;
import com.hassaan.netflixclone.R;
import com.hassaan.netflixclone.StreamBeekeeper;

public class Beekeeper extends AppCompatActivity {
    private RequestQueue mRequestQueue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

    }
    public void watch(View view){
        Intent intent = new Intent(this, StreamBeekeeper.class);
        startActivity(intent);
    }
    public void prev(View view){

        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
    }


}