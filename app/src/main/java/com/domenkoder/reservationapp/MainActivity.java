package com.domenkoder.reservationapp;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    public static final String EXTRA_DEVICE_TYPE = "EXTRA_DEVICE_TYPE";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(0, systemBars.top, 0, systemBars.bottom);
            return insets;
        });

        findViewById(R.id.card_computer).setOnClickListener(v -> openReservation(getString(R.string.device_computer)));
        findViewById(R.id.card_phone).setOnClickListener(v -> openReservation(getString(R.string.device_phone)));
        findViewById(R.id.card_printer).setOnClickListener(v -> openReservation(getString(R.string.device_printer)));
    }

    private void openReservation(String deviceName) {
        Intent intent = new Intent(this, RezervacijaActivity.class);
        intent.putExtra(EXTRA_DEVICE_TYPE, deviceName);
        startActivity(intent);
    }
}