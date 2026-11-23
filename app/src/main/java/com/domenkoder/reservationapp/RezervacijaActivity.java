package com.domenkoder.reservationapp;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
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
    private String selectedContactMethod = "";

    private int selectedYear = -1;
    private int selectedMonth = -1;
    private int selectedDay = -1;
    private int selectedHour = -1;
    private int selectedMinute = -1;

    private boolean isDateSelected = false;
    private boolean isTimeSelected = false;

    private TextView tvHeaderDevice;
    private EditText etFullName;
    private EditText etEmail;
    private EditText etPhone;
    private Spinner spinnerServiceType;
    private EditText etIssueDescription;
    private Button btnSelectDate;
    private TextView tvSelectedDate;
    private Button btnSelectTime;
    private TextView tvSelectedTime;
    private RadioGroup rgContactMethod;
    private Button btnConfirmReservation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_rezervacija);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initViews();

        if (getIntent() != null && getIntent().hasExtra(MainActivity.EXTRA_DEVICE_TYPE)) {
            selectedDevice = getIntent().getStringExtra(MainActivity.EXTRA_DEVICE_TYPE);
        } else {
            selectedDevice = getString(R.string.device_computer);
        }

        tvHeaderDevice.setText(getString(R.string.title_reservation_form, selectedDevice));

        setupSpinner();
        setupDateTimePickers();
        setupRadioGroup();

        btnConfirmReservation.setOnClickListener(v -> validateAndShowSummaryDialog());
    }

    private void initViews() {
        tvHeaderDevice = findViewById(R.id.tv_header_device);
        etFullName = findViewById(R.id.et_full_name);
        etEmail = findViewById(R.id.et_email);
        etPhone = findViewById(R.id.et_phone);
        spinnerServiceType = findViewById(R.id.spinner_service_type);
        etIssueDescription = findViewById(R.id.et_issue_description);
        btnSelectDate = findViewById(R.id.btn_select_date);
        tvSelectedDate = findViewById(R.id.tv_selected_date);
        btnSelectTime = findViewById(R.id.btn_select_time);
        tvSelectedTime = findViewById(R.id.tv_selected_time);
        rgContactMethod = findViewById(R.id.rg_contact_method);
        btnConfirmReservation = findViewById(R.id.btn_confirm_reservation);
    }

    private void setupSpinner() {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.array_service_types,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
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
        Calendar calendar = Calendar.getInstance();

        btnSelectDate.setOnClickListener(v -> {
            int year = isDateSelected ? selectedYear : calendar.get(Calendar.YEAR);
            int month = isDateSelected ? selectedMonth : calendar.get(Calendar.MONTH);
            int day = isDateSelected ? selectedDay : calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    RezervacijaActivity.this,
                    (view, year1, month1, dayOfMonth) -> {
                        selectedYear = year1;
                        selectedMonth = month1;
                        selectedDay = dayOfMonth;
                        isDateSelected = true;
                        updateDateDisplay();
                    },
                    year, month, day
            );
            datePickerDialog.show();
        });

        btnSelectTime.setOnClickListener(v -> {
            int hour = isTimeSelected ? selectedHour : calendar.get(Calendar.HOUR_OF_DAY);
            int minute = isTimeSelected ? selectedMinute : calendar.get(Calendar.MINUTE);

            TimePickerDialog timePickerDialog = new TimePickerDialog(
                    RezervacijaActivity.this,
                    (view, hourOfDay, minute1) -> {
                        selectedHour = hourOfDay;
                        selectedMinute = minute1;
                        isTimeSelected = true;
                        updateTimeDisplay();
                    },
                    hour, minute, true
            );
            timePickerDialog.show();
        });
    }

    private void updateDateDisplay() {
        if (isDateSelected) {
            String dateStr = String.format(Locale.getDefault(), "%02d. %02d. %d", selectedDay, selectedMonth + 1, selectedYear);
            tvSelectedDate.setText(getString(R.string.label_select_date_formatted, dateStr));
        }
    }

    private void updateTimeDisplay() {
        if (isTimeSelected) {
            String timeStr = String.format(Locale.getDefault(), "%02d:%02d", selectedHour, selectedMinute);
            tvSelectedTime.setText(getString(R.string.label_select_time_formatted, timeStr));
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
            showSummaryDialog(fullName, email, phone, issueDesc);
        }
    }

    private void showSummaryDialog(String fullName, String email, String phone, String issueDesc) {
        String dateStr = String.format(Locale.getDefault(), "%02d. %02d. %d", selectedDay, selectedMonth + 1, selectedYear);
        String timeStr = String.format(Locale.getDefault(), "%02d:%02d", selectedHour, selectedMinute);

        String summaryText = getString(
                R.string.dialog_summary_format,
                selectedDevice,
                selectedServiceType,
                fullName,
                email,
                phone,
                dateStr,
                timeStr,
                selectedContactMethod,
                issueDesc
        );

        new AlertDialog.Builder(this)
                .setTitle(R.string.dialog_title_summary)
                .setMessage(summaryText)
                .setPositiveButton(R.string.dialog_btn_confirm, (dialog, which) -> {
                    Toast.makeText(RezervacijaActivity.this,
                            getString(R.string.toast_reservation_submitted),
                            Toast.LENGTH_LONG).show();
                    finish();
                })
                .setNegativeButton(R.string.dialog_btn_cancel, (dialog, which) -> dialog.dismiss())
                .setCancelable(false)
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
        selectedYear = savedInstanceState.getInt("selectedYear", -1);
        selectedMonth = savedInstanceState.getInt("selectedMonth", -1);
        selectedDay = savedInstanceState.getInt("selectedDay", -1);
        selectedHour = savedInstanceState.getInt("selectedHour", -1);
        selectedMinute = savedInstanceState.getInt("selectedMinute", -1);
        isDateSelected = savedInstanceState.getBoolean("isDateSelected", false);
        isTimeSelected = savedInstanceState.getBoolean("isTimeSelected", false);

        updateDateDisplay();
        updateTimeDisplay();
    }
}
