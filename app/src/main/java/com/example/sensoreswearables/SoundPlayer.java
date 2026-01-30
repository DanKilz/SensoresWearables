package com.example.sensoreswearables;

import android.content.Context;
import android.media.MediaPlayer;

public class SoundPlayer {

    private final Context context;

    public SoundPlayer(Context context) {
        this.context = context;
    }

    public void playSound(int resourceId) {
        MediaPlayer mediaPlayer = MediaPlayer.create(context, resourceId);
        mediaPlayer.setOnCompletionListener(MediaPlayer::release);
        mediaPlayer.start();
    }
}
