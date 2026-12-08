package com.example.projet_dm_mahdi_turki_saifeddin_triki;

public class Product {
    public int id;
    public String name, category, phone, imageUri;
    public double price;
    public int sellerId;

    public Product(int id, String name, double price, String category,
                   String phone, String imageUri, int sellerId) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
        this.phone = phone;
        this.imageUri = imageUri;
        this.sellerId = sellerId;
    }

    public Product(int id, String name, double price, String category,
                   String phone, String imageUri) {
        this(id, name, price, category, phone, imageUri, 0);
    }
}
