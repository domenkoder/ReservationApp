package com.domenkoder.reservationapp;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;
import java.util.Locale;

public class RezervacijaActivity extends AppCompatActivity {

    private String selectedDevice = "";
    private String selectedServiceType = "";
    private String selectedContactMethod = "E-pošta";

    private int selectedYear = 2026;
    private int selectedMonth = 11; // December (0-based)
    private int selectedDay = 3;
    private int selectedHour = 14;
    private int selectedMinute = 30;

    private boolean isDateSelected = true;
    private boolean isTimeSelected = true;

    private TextView tvHeaderDevice;
    private ImageView btnBack;
    private EditText etFullName;
    private EditText etEmail;
    private EditText etPhone;
    private Spinner spinnerServiceType;
    private EditText etIssueDescription;
    private View containerSelectDate;
    private TextView tvSelectedDate;
    private View containerSelectTime;
    private TextView tvSelectedTime;
    private RadioGroup rgContactMethod;
    private View btnConfirmReservation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_rezervacija);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(0, systemBars.top, 0, systemBars.bottom);
            return insets;
        });

        initViews();

        if (getIntent() != null && getIntent().hasExtra(MainActivity.EXTRA_DEVICE_TYPE)) {
            selectedDevice = getIntent().getStringExtra(MainActivity.EXTRA_DEVICE_TYPE);
        } else {
            selectedDevice = getString(R.string.device_computer);
        }

        tvHeaderDevice.setText(getString(R.string.header_rezervacija_title, selectedDevice));
        btnBack.setOnClickListener(v -> finish());

        setupSpinner();
        setupDateTimePickers();
        setupRadioGroup();

        btnConfirmReservation.setOnClickListener(v -> validateAndShowSummaryDialog());
    }

    private void initViews() {
        tvHeaderDevice = findViewById(R.id.tv_header_device);
        btnBack = findViewById(R.id.btn_back);
        etFullName = findViewById(R.id.et_full_name);
        etEmail = findViewById(R.id.et_email);
        etPhone = findViewById(R.id.et_phone);
        spinnerServiceType = findViewById(R.id.spinner_service_type);
        etIssueDescription = findViewById(R.id.et_issue_description);
        containerSelectDate = findViewById(R.id.container_select_date);
        tvSelectedDate = findViewById(R.id.tv_selected_date);
        containerSelectTime = findViewById(R.id.container_select_time);
        tvSelectedTime = findViewById(R.id.tv_selected_time);
        rgContactMethod = findViewById(R.id.rg_contact_method);
        btnConfirmReservation = findViewById(R.id.btn_confirm_reservation);
    }

    private void setupSpinner() {
        String[] serviceTypes = getResources().getStringArray(R.array.array_service_types);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, R.layout.spinner_item, serviceTypes) {
            @NonNull
            @Override
            public View getDropDownView(int position, View convertView, @NonNull ViewGroup parent) {
                View view = super.getDropDownView(position, convertView, parent);
                TextView tv = view instanceof TextView ? (TextView) view : view.findViewById(R.id.tv_spinner_item);
                if (position == spinnerServiceType.getSelectedItemPosition()) {
                    view.setBackgroundColor(Color.parseColor("#D9E5F6"));
                    if (tv != null) {
                        tv.setTextColor(Color.parseColor("#27426A"));
                        tv.setTypeface(null, Typeface.BOLD);
                    }
                } else {
                    view.setBackgroundColor(Color.TRANSPARENT);
                    if (tv != null) {
                        tv.setTextColor(Color.parseColor("#1B2E4B"));
                        tv.setTypeface(null, Typeface.NORMAL);
                    }
                }
                return view;
            }
        };
        adapter.setDropDownViewResource(R.layout.spinner_dropdown_item);
        spinnerServiceType.setAdapter(adapter);

        spinnerServiceType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedServiceType = parent.getItemAtPosition(position).toString();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                selectedServiceType = "";
            }
        });
    }

    private void setupDateTimePickers() {
        updateDateDisplay();
        updateTimeDisplay();

        containerSelectDate.setOnClickListener(v -> {
            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    RezervacijaActivity.this,
                    R.style.CustomDatePickerTheme,
                    (view, year, month, dayOfMonth) -> {
                        selectedYear = year;
                        selectedMonth = month;
                        selectedDay = dayOfMonth;
                        isDateSelected = true;
                        updateDateDisplay();
                    },
                    selectedYear, selectedMonth, selectedDay
            );
            datePickerDialog.show();
        });

        containerSelectTime.setOnClickListener(v -> {
            TimePickerDialog timePickerDialog = new TimePickerDialog(
                    RezervacijaActivity.this,
                    R.style.CustomTimePickerTheme,
                    (view, hourOfDay, minute) -> {
                        selectedHour = hourOfDay;
                        selectedMinute = minute;
                        isTimeSelected = true;
                        updateTimeDisplay();
                    },
                    selectedHour, selectedMinute, true
            );
            timePickerDialog.show();
        });
    }

    private void updateDateDisplay() {
        if (isDateSelected) {
            String dateStr = String.format(Locale.getDefault(), "%02d. %02d. %d", selectedDay, selectedMonth + 1, selectedYear);
            tvSelectedDate.setText(dateStr);
        }
    }

    private void updateTimeDisplay() {
        if (isTimeSelected) {
            String timeStr = String.format(Locale.getDefault(), "%02d:%02d", selectedHour, selectedMinute);
            tvSelectedTime.setText(timeStr);
        }
    }

    private void setupRadioGroup() {
        rgContactMethod.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId != -1) {
                RadioButton rb = findViewById(checkedId);
                if (rb != null) {
                    selectedContactMethod = rb.getText().toString();
                    Toast.makeText(RezervacijaActivity.this,
                            getString(R.string.toast_contact_method_changed, selectedContactMethod),
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void validateAndShowSummaryDialog() {
        String fullName = etFullName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String issueDesc = etIssueDescription.getText().toString().trim();

        boolean isFormValid = true;

        if (TextUtils.isEmpty(fullName)) {
            etFullName.setError(getString(R.string.error_field_required));
            isFormValid = false;
        }

        if (TextUtils.isEmpty(email)) {
            etEmail.setError(getString(R.string.error_field_required));
            isFormValid = false;
        }

        if (TextUtils.isEmpty(phone)) {
            etPhone.setError(getString(R.string.error_field_required));
            isFormValid = false;
        }

        if (TextUtils.isEmpty(issueDesc)) {
            etIssueDescription.setError(getString(R.string.error_field_required));
            isFormValid = false;
        }

        if (!isDateSelected) {
            Toast.makeText(this, getString(R.string.error_select_date), Toast.LENGTH_SHORT).show();
            isFormValid = false;
        }

        if (!isTimeSelected) {
            Toast.makeText(this, getString(R.string.error_select_time), Toast.LENGTH_SHORT).show();
            isFormValid = false;
        }

        if (isDateSelected && isTimeSelected) {
            Calendar selectedCal = Calendar.getInstance();
            selectedCal.set(selectedYear, selectedMonth, selectedDay, selectedHour, selectedMinute, 0);

            Calendar now = Calendar.getInstance();
            if (selectedCal.before(now)) {
                Toast.makeText(this, getString(R.string.error_date_past), Toast.LENGTH_LONG).show();
                isFormValid = false;
            }
        }

        if (rgContactMethod.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, getString(R.string.error_select_contact), Toast.LENGTH_SHORT).show();
            isFormValid = false;
        }

        if (isFormValid) {
            showSummaryDialog(fullName);
        }
    }

    private void showSummaryDialog(String fullName) {
        String dateStr = String.format(Locale.getDefault(), "%02d. %02d. %d", selectedDay, selectedMonth + 1, selectedYear);
        String timeStr = String.format(Locale.getDefault(), "%02d:%02d", selectedHour, selectedMinute);

        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_summary, null);

        TextView tvDeviceService = dialogView.findViewById(R.id.tv_dialog_device_service);
        TextView tvName = dialogView.findViewById(R.id.tv_dialog_name);
        TextView tvDateTime = dialogView.findViewById(R.id.tv_dialog_datetime);
        TextView tvContactMethod = dialogView.findViewById(R.id.tv_dialog_contact_method);

        tvDeviceService.setText(getString(R.string.dialog_summary_device_service, selectedDevice, selectedServiceType));
        tvName.setText(fullName);
        tvDateTime.setText(getString(R.string.dialog_summary_datetime, dateStr, timeStr));
        tvContactMethod.setText(getString(R.string.dialog_summary_contact_method, selectedContactMethod));

        new AlertDialog.Builder(this, R.style.CustomAlertDialogTheme)
                .setTitle(R.string.dialog_summary_title)
                .setView(dialogView)
                .setPositiveButton(R.string.dialog_btn_confirm, (dialog, which) -> {
                    Toast.makeText(RezervacijaActivity.this,
                            getString(R.string.toast_reservation_submitted),
                            Toast.LENGTH_LONG).show();
                    finish();
                })
                .setNegativeButton(R.string.dialog_btn_cancel, (dialog, which) -> dialog.dismiss())
                .setCancelable(true)
                .show();
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("selectedYear", selectedYear);
        outState.putInt("selectedMonth", selectedMonth);
        outState.putInt("selectedDay", selectedDay);
        outState.putInt("selectedHour", selectedHour);
        outState.putInt("selectedMinute", selectedMinute);
        outState.putBoolean("isDateSelected", isDateSelected);
        outState.putBoolean("isTimeSelected", isTimeSelected);
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        selectedYear = savedInstanceState.getInt("selectedYear", 2026);
        selectedMonth = savedInstanceState.getInt("selectedMonth", 11);
        selectedDay = savedInstanceState.getInt("selectedDay", 3);
        selectedHour = savedInstanceState.getInt("selectedHour", 14);
        selectedMinute = savedInstanceState.getInt("selectedMinute", 30);
        isDateSelected = savedInstanceState.getBoolean("isDateSelected", true);
        isTimeSelected = savedInstanceState.getBoolean("isTimeSelected", true);

        updateDateDisplay();
        updateTimeDisplay();
    }
}