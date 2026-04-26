package com.feisal.tugas5;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.util.ArrayList;
import java.util.List;

public class SeminarFormActivity extends AppCompatActivity {

    public static final String EXTRA_USERNAME = "extra_username";
    private static final String[] SEMINAR_OPTIONS = {
            "-- Pilih Seminar --",
            "Seminar AI & Machine Learning",
            "Seminar Cybersecurity Fundamentals",
            "Seminar Mobile App Development",
            "Seminar Cloud Computing",
            "Seminar UI/UX Design",
            "Seminar Data Science & Analytics"
    };

    private TextInputLayout     tilNama, tilEmail, tilHp;
    private TextInputEditText   etNama, etEmail, etHp;
    private RadioGroup          rgGender;
    private RadioButton         rbLaki, rbPerempuan;
    private Spinner             spinnerSeminar;
    private CheckBox            cbAgreement;
    private TextView            tvAgreementError;
    private MaterialButton      btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seminar_form);

        // ─── Toolbar ─────────────────────────────────────────────────────────
        Toolbar toolbar = findViewById(R.id.toolbar_form);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Form Pendaftaran Seminar");
        }
        toolbar.setNavigationOnClickListener(v -> onBackPressed());

        tilNama         = findViewById(R.id.til_form_nama);
        tilEmail        = findViewById(R.id.til_form_email);
        tilHp           = findViewById(R.id.til_form_hp);
        etNama          = findViewById(R.id.et_form_nama);
        etEmail         = findViewById(R.id.et_form_email);
        etHp            = findViewById(R.id.et_form_hp);
        rgGender        = findViewById(R.id.rg_form_gender);
        rbLaki          = findViewById(R.id.rb_laki);
        rbPerempuan     = findViewById(R.id.rb_perempuan);
        spinnerSeminar  = findViewById(R.id.spinner_seminar);
        cbAgreement     = findViewById(R.id.cb_agreement);
        tvAgreementError= findViewById(R.id.tv_agreement_error);
        btnSubmit       = findViewById(R.id.btn_submit_form);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, SEMINAR_OPTIONS);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSeminar.setAdapter(adapter);

        // ─── Real-time validation ─────────────────────────────────────────────
        setupRealTimeValidation();

        // ─── Submit button ────────────────────────────────────────────────────
        btnSubmit.setOnClickListener(v -> {
            if (validateAll()) showConfirmDialog();
        });
    }
    private void setupRealTimeValidation() {

        // Nama: must not be empty
        etNama.addTextChangedListener(new SimpleTextWatcher() {
            @Override public void afterTextChanged(Editable s) {
                validateNama(s.toString());
            }
        });

        // Email: must contain "@"
        etEmail.addTextChangedListener(new SimpleTextWatcher() {
            @Override public void afterTextChanged(Editable s) {
                validateEmail(s.toString());
            }
        });

        // Phone: digits-only, 10-13 chars, starts "08"
        etHp.addTextChangedListener(new SimpleTextWatcher() {
            @Override public void afterTextChanged(Editable s) {
                validatePhone(s.toString());
            }
        });

        // Checkbox: clear error when checked
        cbAgreement.setOnCheckedChangeListener((btn, isChecked) -> {
            if (isChecked) tvAgreementError.setVisibility(View.GONE);
        });
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  Individual field validators (return true = valid)
    // ──────────────────────────────────────────────────────────────────────────

    private boolean validateNama(String value) {
        if (value.trim().isEmpty()) {
            tilNama.setError("Nama tidak boleh kosong");
            return false;
        }
        tilNama.setError(null);
        return true;
    }

    private boolean validateEmail(String value) {
        if (value.trim().isEmpty()) {
            tilEmail.setError("Email tidak boleh kosong");
            return false;
        }
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(value).matches()) {
            tilEmail.setError("Format email tidak valid (contoh: nama@mail.com)");
            return false;
        }

        tilEmail.setError(null);
        return true;
    }

    private boolean validatePhone(String value) {
        if (value.trim().isEmpty()) {
            tilHp.setError("Nomor HP tidak boleh kosong");
            return false;
        }
        if (!value.matches("\\d+")) {
            tilHp.setError("Nomor HP hanya boleh berisi angka");
            return false;
        }
        if (!value.startsWith("08")) {
            tilHp.setError("Nomor HP harus diawali dengan '08'");
            return false;
        }
        if (value.length() < 10 || value.length() > 13) {
            tilHp.setError("Panjang nomor HP harus 10–13 digit");
            return false;
        }
        tilHp.setError(null);
        return true;
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  Full-form validation (called on Submit click)
    // ──────────────────────────────────────────────────────────────────────────

    private boolean validateAll() {
        boolean valid = true;

        valid &= validateNama(etNama.getText().toString());
        valid &= validateEmail(etEmail.getText().toString());
        valid &= validatePhone(etHp.getText().toString());

        // Gender
        if (rgGender.getCheckedRadioButtonId() == -1) {
            // Briefly tint the group label to draw attention
            TextView tvGenderLabel = findViewById(R.id.tv_gender_label);
            tvGenderLabel.setError("Pilih jenis kelamin");
            valid = false;
        }

        // Seminar Spinner – index 0 is the placeholder
        if (spinnerSeminar.getSelectedItemPosition() == 0) {
            TextView tvSpinnerError = findViewById(R.id.tv_spinner_error);
            tvSpinnerError.setVisibility(View.VISIBLE);
            valid = false;
        } else {
            TextView tvSpinnerError = findViewById(R.id.tv_spinner_error);
            tvSpinnerError.setVisibility(View.GONE);
        }

        // Checkbox
        if (!cbAgreement.isChecked()) {
            tvAgreementError.setVisibility(View.VISIBLE);
            valid = false;
        } else {
            tvAgreementError.setVisibility(View.GONE);
        }

        return valid;
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  Confirmation dialog
    // ──────────────────────────────────────────────────────────────────────────

    private void showConfirmDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Konfirmasi Pendaftaran")
                .setMessage("Apakah data yang Anda isi sudah benar?")
                .setIcon(android.R.drawable.ic_dialog_info)
                .setPositiveButton("Ya", (dialog, which) -> navigateToResult())
                .setNegativeButton("Tidak", (dialog, which) -> dialog.dismiss())
                .setCancelable(false)
                .show();
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  Navigate to Result page, passing all collected data
    // ──────────────────────────────────────────────────────────────────────────

    private void navigateToResult() {
        String nama    = etNama.getText().toString().trim();
        String email   = etEmail.getText().toString().trim();
        String hp      = etHp.getText().toString().trim();
        String gender  = rbLaki.isChecked() ? "Laki-laki" : "Perempuan";
        String seminar = spinnerSeminar.getSelectedItem().toString();

        Intent intent = new Intent(SeminarFormActivity.this, SeminarResultActivity.class);
        intent.putExtra(SeminarResultActivity.EXTRA_NAMA,    nama);
        intent.putExtra(SeminarResultActivity.EXTRA_EMAIL,   email);
        intent.putExtra(SeminarResultActivity.EXTRA_HP,      hp);
        intent.putExtra(SeminarResultActivity.EXTRA_GENDER,  gender);
        intent.putExtra(SeminarResultActivity.EXTRA_SEMINAR, seminar);
        startActivity(intent);
        overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  Helper: no-op TextWatcher base class (reduces boilerplate)
    // ──────────────────────────────────────────────────────────────────────────

    private abstract static class SimpleTextWatcher implements TextWatcher {
        @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
        @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
    }
}
