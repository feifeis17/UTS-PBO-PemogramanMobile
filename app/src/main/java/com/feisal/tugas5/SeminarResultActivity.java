package com.feisal.tugas5;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.button.MaterialButton;

/**
 * SeminarResultActivity – displays a summary of the completed seminar registration.
 *
 * Receives all form data via Intent extras, shows them in a card layout,
 * and provides a button to return to the Home page.
 */
public class SeminarResultActivity extends AppCompatActivity {

    // ─── Intent extra keys ─────────────────────────────────────────────────────
    public static final String EXTRA_NAMA    = "result_nama";
    public static final String EXTRA_EMAIL   = "result_email";
    public static final String EXTRA_HP      = "result_hp";
    public static final String EXTRA_GENDER  = "result_gender";
    public static final String EXTRA_SEMINAR = "result_seminar";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seminar_result);

        // ─── Toolbar ──────────────────────────────────────────────────────────
        Toolbar toolbar = findViewById(R.id.toolbar_result);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(false);   // no back – user uses button
            getSupportActionBar().setTitle("Hasil Pendaftaran");
        }

        // ─── Read extras ──────────────────────────────────────────────────────
        String nama    = getIntent().getStringExtra(EXTRA_NAMA);
        String email   = getIntent().getStringExtra(EXTRA_EMAIL);
        String hp      = getIntent().getStringExtra(EXTRA_HP);
        String gender  = getIntent().getStringExtra(EXTRA_GENDER);
        String seminar = getIntent().getStringExtra(EXTRA_SEMINAR);

        // ─── Bind & populate views ────────────────────────────────────────────
        ((TextView) findViewById(R.id.tv_result_nama)).setText(nama);
        ((TextView) findViewById(R.id.tv_result_email)).setText(email);
        ((TextView) findViewById(R.id.tv_result_hp)).setText(hp);
        ((TextView) findViewById(R.id.tv_result_gender)).setText(gender);
        ((TextView) findViewById(R.id.tv_result_seminar)).setText(seminar);

        // ─── Back to Home button ──────────────────────────────────────────────
        MaterialButton btnBackHome = findViewById(R.id.btn_back_to_home);
        btnBackHome.setOnClickListener(v -> {
            // Clear the form + result from back stack; land on HomeActivity
            Intent intent = new Intent(SeminarResultActivity.this, HomeActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
            overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
            finish();
        });
    }
}
