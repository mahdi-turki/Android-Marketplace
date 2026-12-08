package com.example.projet_dm_mahdi_turki_saifeddin_triki;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Arrays;

public class addProductActivity extends AppCompatActivity {

    EditText etName, etPrice, etPhone;
    Spinner spCategory;
    ImageView imgPreview;
    Button btnPick, btnPublish;
    Uri selectedImage = null;
    Helper db;

    ActivityResultLauncher<String[]> picker = registerForActivityResult(
            new ActivityResultContracts.OpenDocument(), uri -> {
                if (uri != null) {
                    getContentResolver().takePersistableUriPermission(
                            uri, Intent.FLAG_GRANT_READ_URI_PERMISSION);
                    selectedImage = uri;
                    imgPreview.setImageURI(uri);
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_product);

        db = new Helper(this);
        etName = findViewById(R.id.nom);
        etPrice = findViewById(R.id.prix);
        etPhone = findViewById(R.id.tel);
        spCategory = findViewById(R.id.cat);
        imgPreview = findViewById(R.id.imgProd);
        btnPick = findViewById(R.id.btnPick);
        btnPublish = findViewById(R.id.btnPublish);

        String[] cats = Arrays.copyOfRange(HomeActivity.CATEGORIES, 1,
                HomeActivity.CATEGORIES.length);
        spCategory.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, cats));

        btnPick.setOnClickListener(v -> picker.launch(new String[]{"image/*"}));

        btnPublish.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String price = etPrice.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();

            if (name.isEmpty() || price.isEmpty() || phone.isEmpty()) {
                Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
                return;
            }

            double priceValue;
            try {
                priceValue = Double.parseDouble(price);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Prix invalide", Toast.LENGTH_SHORT).show();
                return;
            }

            int sellerId = getSharedPreferences("session", MODE_PRIVATE).getInt("userId", 0);

            Product p = new Product(0, name, priceValue,
                    spCategory.getSelectedItem().toString(), phone,
                    selectedImage == null ? null : selectedImage.toString(),
                    sellerId);
            db.addProduct(p);

            Toast.makeText(this, "Produit publié", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}