package com.example.projet_dm_mahdi_turki_saifeddin_triki;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class HomeActivity extends AppCompatActivity {

    public static final String[] CATEGORIES =
            {"All", "Books", "Cameras", "Cars", "Clothes", "Furniture"};

    Helper db;
    RecyclerView recycler;
    ChipGroup chipGroup;
    productAdapter adapter;
    String selectedCategory = "All";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        db = new Helper(this);
        recycler = findViewById(R.id.recycler);
        chipGroup = findViewById(R.id.chipGroup);
        FloatingActionButton fab = findViewById(R.id.fabAdd);
        View btnAccount = findViewById(R.id.btnAccount);

        adapter = new productAdapter(new ArrayList<>(), p -> {
            Intent i = new Intent(HomeActivity.this, ProductDetailActivity.class);
            i.putExtra("id", p.id);
            startActivity(i);
        });
        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setAdapter(adapter);

        for (String cat : CATEGORIES) {
            Chip chip = new Chip(this);
            chip.setText(cat);
            chip.setCheckable(true);
            chip.setChecked(cat.equals("All"));
            chip.setOnClickListener(v -> {
                selectedCategory = cat;
                loadProducts();
            });
            chipGroup.addView(chip);
        }

        fab.setOnClickListener(v ->
                startActivity(new Intent(this, addProductActivity.class)));

        btnAccount.setOnClickListener(v -> showAccountDialog());
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadProducts();
    }

    private void loadProducts() {
        adapter.setItems(db.getProducts(selectedCategory));
    }

    private void showAccountDialog() {
        String nom = getSharedPreferences("session", MODE_PRIVATE).getString("nom", "");
        String mail = getSharedPreferences("session", MODE_PRIVATE).getString("mail", "");

        new AlertDialog.Builder(this)
                .setTitle(nom)
                .setMessage(mail)
                .setPositiveButton("Se déconnecter", (d, w) -> {
                    getSharedPreferences("session", MODE_PRIVATE).edit().clear().apply();
                    Intent i = new Intent(this, LoginActivity.class);
                    i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(i);
                })
                .setNegativeButton("Fermer", null)
                .show();
    }
}
