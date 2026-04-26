package com.feisal.tugas5;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class LoginActivity extends AppCompatActivity {
    private static final String VALID_EMAIL    = "feisal@utb.ac.id";
    private static final String VALID_PASSWORD = "12345678";

    private TextView        tvRegister;
    private Button          btnLogin;
    private TextInputLayout tilEmail, tilPassword;
    private TextInputEditText etEmail, etPassword;
    private ProgressBar     loader;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        ImageView ivBackground = findViewById(R.id.iv_background_kampus);
        Animation fadeInBack = AnimationUtils.loadAnimation(this, R.anim.fade_in_background);
        ivBackground.startAnimation(fadeInBack);

        tvRegister  = findViewById(R.id.tv_go_to_register);
        btnLogin    = findViewById(R.id.btn_login);
        tilEmail    = findViewById(R.id.til_login_email);
        tilPassword = findViewById(R.id.til_login_password);
        etEmail     = findViewById(R.id.et_login_email);
        etPassword  = findViewById(R.id.et_login_password);
        loader      = findViewById(R.id.loading_bar);

        tvRegister.setOnClickListener(v -> {
            startActivity(new Intent(LoginActivity.this, MainActivity.class));
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        });

        btnLogin.setOnClickListener(v -> attemptLogin());
    }
    private void attemptLogin() {
        String email = etEmail.getText().toString().trim();
        String pass  = etPassword.getText().toString();

        boolean hasError = false;
        if (email.isEmpty()) {
            tilEmail.setError("Email tidak boleh kosong");
            hasError = true;
        } else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
        tilEmail.setError("Silahkan cek kembali format email anda");
        hasError = true;
        } else {
            tilEmail.setError(null);
        }

        if (pass.isEmpty()) {
            tilPassword.setError("Password tidak boleh kosong");
            hasError = true;
        } else if (pass.length() < 6) {
            tilPassword.setError("Password minimal 6 karakter");
            hasError = true;
        } else {
            tilPassword.setError(null);
        }

        if (hasError) return;

        btnLogin.setVisibility(View.GONE);
        loader.setVisibility(View.VISIBLE);

        new android.os.Handler().postDelayed(() -> {
            loader.setVisibility(View.GONE);
            btnLogin.setVisibility(View.VISIBLE);
            if (!email.equals(VALID_EMAIL)) {
                // Kalau emailnya aja udah nggak cocok sama hardcode
                loader.setVisibility(View.GONE);
                btnLogin.setVisibility(View.VISIBLE);
                tilEmail.setError("Email ini tidak terdaftar,silahkan Registrasi");
                Toast.makeText(this, "Email salah!", Toast.LENGTH_SHORT).show();

            } else if (!pass.equals(VALID_PASSWORD)) {
                // Kalau email bener, tapi pass meleset
                loader.setVisibility(View.GONE);
                btnLogin.setVisibility(View.VISIBLE);
                tilPassword.setError("Password yang anda masukan keliru, harap cek kembali");
                Toast.makeText(this, "Password salah!", Toast.LENGTH_SHORT).show();

            } else {
                // dua-duanyabener
                Toast.makeText(this, "Login Berhasil! Selamat datang", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(LoginActivity.this, HomeActivity.class);
                intent.putExtra(HomeActivity.EXTRA_USERNAME, email);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            }
        }, 1500);
    }
}
