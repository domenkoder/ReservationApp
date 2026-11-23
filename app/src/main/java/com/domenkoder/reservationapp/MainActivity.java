package com.domenkoder.reservationapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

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
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        View.OnClickListener computerClickListener = v -> openReservation(getString(R.string.device_computer));
        View.OnClickListener phoneClickListener = v -> openReservation(getString(R.string.device_phone));
        View.OnClickListener printerClickListener = v -> openReservation(getString(R.string.device_printer));

        findViewById(R.id.card_computer).setOnClickListener(computerClickListener);
        findViewById(R.id.img_computer).setOnClickListener(computerClickListener);

        findViewById(R.id.card_phone).setOnClickListener(phoneClickListener);
        findViewById(R.id.img_phone).setOnClickListener(phoneClickListener);

        findViewById(R.id.card_printer).setOnClickListener(printerClickListener);
        findViewById(R.id.img_printer).setOnClickListener(printerClickListener);
    }

    private void openReservation(String deviceName) {
        Intent intent = new Intent(this, RezervacijaActivity.class);
        intent.putExtra(EXTRA_DEVICE_TYPE, deviceName);
        startActivity(intent);
    }
}
