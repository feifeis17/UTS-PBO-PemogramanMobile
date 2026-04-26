package com.feisal.tugas5;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

/**
 * HomeActivity – displayed after a successful login.
 *
 * Shows:
 *  • App title  : "Seminar Registration App"
 *  • Welcome msg: username passed from LoginActivity
 *  • CTA button : "Daftar Seminar" → opens SeminarFormActivity
 *  • Logout     : returns to LoginActivity
 */
public class HomeActivity extends AppCompatActivity {

    /** Key used to pass the logged-in user's email between activities. */
    public static final String EXTRA_USERNAME = "extra_username";

    private String username;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Retrieve username from Login
        username = getIntent().getStringExtra(EXTRA_USERNAME);
        if (username == null || username.isEmpty()) username = "Mahasiswa";

        // Bind views
        ImageView     ivBackground = findViewById(R.id.iv_home_background);
        TextView      tvWelcome    = findViewById(R.id.tv_welcome_user);
        MaterialButton btnDaftar   = findViewById(R.id.btn_daftar_seminar);
        MaterialButton btnLogout   = findViewById(R.id.btn_logout);

        // Background animation
        Animation fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in_background);
        ivBackground.startAnimation(fadeIn);

        // Personalised greeting
        tvWelcome.setText("Halo, " + username + " 👋");

        // Navigate to Registration Form
        btnDaftar.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, SeminarFormActivity.class);
            intent.putExtra(SeminarFormActivity.EXTRA_USERNAME, username);
            startActivity(intent);
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        });

        // Logout – clear back stack and go back to Login
        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
        });
    }
}
