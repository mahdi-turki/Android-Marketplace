package com.example.projet_dm_mahdi_turki_saifeddin_triki;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private Helper helper;
    private EditText mail, pwd;
    private Button login, register;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        helper = new Helper(this);

        mail = findViewById(R.id.mail);
        pwd = findViewById(R.id.pwd);
        login = findViewById(R.id.login);
        register = findViewById(R.id.register);

        login.setOnClickListener(v -> {
            String mailText = mail.getText().toString().trim();
            String pwdText = pwd.getText().toString();

            if (mailText.isEmpty() || pwdText.isEmpty()) {
                Toast.makeText(this, "Veuillez remplir tous les champs",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Compte u = helper.login(mailText, pwdText);

            if (u != null) {
                getSharedPreferences("session", MODE_PRIVATE)
                        .edit()
                        .putInt("userId", u.getId())
                        .putString("nom", u.getNomPrenom())
                        .putString("mail", u.getMail())
                        .apply();

                startActivity(new Intent(this, HomeActivity.class));
                finish();
            } else {
                Toast.makeText(this,
                        "Email ou mot de passe incorrect",
                        Toast.LENGTH_SHORT).show();
            }
        });

        register.setOnClickListener(v ->
                startActivity(new Intent(LoginActivity.this, RegisterActivity.class)));
    }
}
