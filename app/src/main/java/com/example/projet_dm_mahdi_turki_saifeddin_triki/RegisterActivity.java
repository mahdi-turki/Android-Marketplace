package com.example.projet_dm_mahdi_turki_saifeddin_triki;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;

import android.content.Intent;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;


public class RegisterActivity extends AppCompatActivity {

    private Helper helper;


    private EditText nomPren, tel, mail, pwd;

    private Button registerAcc, backLog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);
        helper = new Helper(this);


        nomPren = findViewById(R.id.nomPren);
        tel = findViewById(R.id.tel);
        mail = findViewById(R.id.mail);
        pwd = findViewById(R.id.pwd);

        registerAcc = findViewById(R.id.registerAcc);
        backLog = findViewById(R.id.backToLogin);

        backLog.setOnClickListener(v -> {
            Intent intent = new Intent(this, LoginActivity.class);
            startActivity(intent);
        });

        registerAcc.setOnClickListener(v -> {
            String nomPrenText = nomPren.getText().toString();
            String telText = tel.getText().toString();
            String mailText = mail.getText().toString();
            String pwdText = pwd.getText().toString();
            if (nomPrenText.isEmpty() || telText.isEmpty() || mailText.isEmpty() || pwdText.isEmpty()) {
                Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
            } else if (helper.emailExists(mailText)) {
                Toast.makeText(this, "Cet email est déjà utilisé", Toast.LENGTH_SHORT).show();
            } else {
                Compte u = new Compte(0,nomPrenText, telText, mailText, pwdText);
                if (helper.insertUser(u)) {
                    Toast.makeText(this, "Compte créé avec succès", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(this, LoginActivity.class));
                    finish();
                } else {
                    Toast.makeText(this, "Erreur lors de la création", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
