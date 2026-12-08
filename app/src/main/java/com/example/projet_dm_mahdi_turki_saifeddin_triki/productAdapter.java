package com.example.projet_dm_mahdi_turki_saifeddin_triki;

import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class productAdapter extends RecyclerView.Adapter<productAdapter.VH> {

    public interface OnProductClick { void onClick(Product p); }

    private List<Product> items;
    private final OnProductClick listener;

    public productAdapter(List<Product> items, OnProductClick listener) {
        this.items = items;
        this.listener = listener;
    }

    public void setItems(List<Product> items) {
        this.items = items;
        notifyDataSetChanged();
    }

    static class VH extends RecyclerView.ViewHolder {
        ImageView img;
        TextView name, price;
        VH(View v) {
            super(v);
            img = v.findViewById(R.id.imgProduct);
            name = v.findViewById(R.id.tvName);
            price = v.findViewById(R.id.tvPrice);
        }
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.carte_produit, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        Product p = items.get(position);
        h.name.setText(p.name);
        h.price.setText("TND " + p.price);
        if (p.imageUri != null) {
            h.img.setImageURI(Uri.parse(p.imageUri));
        } else {
            h.img.setImageResource(android.R.drawable.ic_menu_gallery);
        }
        h.itemView.setOnClickListener(v -> listener.onClick(p));
    }

    @Override
    public int getItemCount() { return items.size(); }
}