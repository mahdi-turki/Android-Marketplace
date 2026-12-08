package com.example.projet_dm_mahdi_turki_saifeddin_triki;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ProductDetailActivity extends AppCompatActivity {

    Helper db;
    ImageView img;
    TextView tvName, tvPrice, tvSeller, tvPhone, tvOtherTitle;
    RecyclerView recyclerOthers;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_product_detail);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        db = new Helper(this);
        img = findViewById(R.id.imgProduct);
        tvName = findViewById(R.id.tvName);
        tvPrice = findViewById(R.id.tvPrice);
        tvSeller = findViewById(R.id.tvSeller);
        tvPhone = findViewById(R.id.tvPhone);
        tvOtherTitle = findViewById(R.id.tvOtherTitle);
        recyclerOthers = findViewById(R.id.recyclerOthers);

        int id = getIntent().getIntExtra("id", -1);
        Product p = db.getProduct(id);
        if (p == null) {
            Toast.makeText(this, "Produit introuvable", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        if (p.imageUri != null) {
            img.setImageURI(Uri.parse(p.imageUri));
        } else {
            img.setImageResource(android.R.drawable.ic_menu_gallery);
        }
        tvName.setText(p.name);
        tvPrice.setText("TND " + p.price);

        String sellerName = db.getSellerName(p.sellerId);
        tvSeller.setText(sellerName != null ? sellerName : "Vendeur inconnu");

        tvPhone.setText(p.phone);
        tvPhone.setPaintFlags(tvPhone.getPaintFlags() | Paint.UNDERLINE_TEXT_FLAG);
        tvPhone.setOnClickListener(v -> {
            Intent dial = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + Uri.encode(p.phone)));
            try {
                startActivity(dial);
            } catch (ActivityNotFoundException e) {
                Toast.makeText(this, "Aucune application d'appel disponible",
                        Toast.LENGTH_SHORT).show();
            }
        });

        List<Product> others = new ArrayList<>();
        if (sellerName != null) {
            others = db.getProductsBySeller(p.sellerId, p.id);
        }

        if (others.isEmpty()) {
            tvOtherTitle.setText("Aucun autre produit de ce vendeur");
            recyclerOthers.setVisibility(View.GONE);
        } else {
            tvOtherTitle.setText("Autres produits de " + sellerName);
            productAdapter adapter = new productAdapter(others, op -> {
                Intent i = new Intent(ProductDetailActivity.this, ProductDetailActivity.class);
                i.putExtra("id", op.id);
                startActivity(i);
            });
            recyclerOthers.setLayoutManager(new LinearLayoutManager(this));
            recyclerOthers.setNestedScrollingEnabled(false);
            recyclerOthers.setAdapter(adapter);
        }
    }
}
