package com.example.sensoreswearables;

import android.app.Activity;
import android.content.Intent;
import android.media.AudioDeviceInfo;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.TextView;

import com.example.sensoreswearables.databinding.ActivityMainBinding;

public class MainActivity extends Activity implements AudioHelper.AudioDeviceListener {

    private TextView mTextView;
    private ActivityMainBinding binding;
    private AudioHelper audioHelper;
    private SoundPlayer soundPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        mTextView = binding.text;

        audioHelper = new AudioHelper(this);
        soundPlayer = new SoundPlayer(this);
        audioHelper.registerAudioDeviceCallback(this);

        updateAudioStatus();
        if (audioHelper.audioOutputAvailable(AudioDeviceInfo.TYPE_BLUETOOTH_A2DP)) {
            soundPlayer.playSound(R.raw.notification);
        }
    }

    private void updateAudioStatus() {
        boolean isSpeakerAvailable = audioHelper.audioOutputAvailable(AudioDeviceInfo.TYPE_BUILTIN_SPEAKER);
        boolean isBluetoothHeadsetConnected = audioHelper.audioOutputAvailable(AudioDeviceInfo.TYPE_BLUETOOTH_A2DP);

        if (!isBluetoothHeadsetConnected) {
            mTextView.setText("Conecte um fone de ouvido Bluetooth.");
            Intent intent = new Intent(Settings.ACTION_BLUETOOTH_SETTINGS);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            intent.putExtra("EXTRA_CONNECTION_ONLY", true);
            intent.putExtra("EXTRA_CLOSE_ON_CONNECT", true);
            intent.putExtra("android.bluetooth.devicepicker.extra.FILTER_TYPE", 1);
            startActivity(intent);
        } else {
            String text = "Speaker available: " + isSpeakerAvailable +
                    "\nBluetooth A2DP connected: " + isBluetoothHeadsetConnected;
            mTextView.setText(text);
        }
    }

    @Override
    public void onBluetoothA2dpConnected() {
        updateAudioStatus();
        soundPlayer.playSound(R.raw.notification);
    }

    @Override
    public void onBluetoothA2dpDisconnected() {
        updateAudioStatus();
    }
}
