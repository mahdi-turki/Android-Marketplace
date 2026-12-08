package com.example.projet_dm_mahdi_turki_saifeddin_triki;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class Helper extends SQLiteOpenHelper {

    public static final String DB_NAME = "marketplace.db";
    public static final int DB_VERSION = 3;

    // Table user
    public static final String TABLE_USER = "user";
    public static final String COL_ID = "_id";
    public static final String COL_NOM = "nomPren";
    public static final String COL_TEL = "tel";
    public static final String COL_MAIL = "mail";
    public static final String COL_PWD = "pwd";

    public static final String TABLE_PRODUCT = "products";
    public static final String DEFAULT_MAIL = "test@test.com";
    public static final String DEFAULT_PWD = "123456";

    public Helper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_USER + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_NOM + " TEXT, "
                + COL_TEL + " TEXT, "
                + COL_MAIL + " TEXT UNIQUE, "
                + COL_PWD + " TEXT)");

        db.execSQL("CREATE TABLE " + TABLE_PRODUCT + " ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "name TEXT, "
                + "price REAL, "
                + "category TEXT, "
                + "phone TEXT, "
                + "image TEXT, "
                + "seller_id INTEGER DEFAULT 0)");

        ContentValues cv = new ContentValues();
        cv.put(COL_NOM, "Mahdi Turki");
        cv.put(COL_TEL, "00000000");
        cv.put(COL_MAIL, DEFAULT_MAIL);
        cv.put(COL_PWD, DEFAULT_PWD);
        db.insert(TABLE_USER, null, cv);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 2) {
            // la v1 n'avait pas la table products : on repart de zéro
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_USER);
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_PRODUCT);
            onCreate(db);
            return;
        }
        if (oldVersion < 3) {
            // v3 : on ajoute le vendeur, sans perdre les données existantes
            db.execSQL("ALTER TABLE " + TABLE_PRODUCT
                    + " ADD COLUMN seller_id INTEGER DEFAULT 0");
        }
    }


    public boolean insertUser(Compte u) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_NOM, u.getNomPrenom());
        values.put(COL_TEL, u.getTel());
        values.put(COL_MAIL, u.getMail());
        values.put(COL_PWD, u.getPwd());
        return db.insert(TABLE_USER, null, values) != -1;
    }

    public boolean emailExists(String mail) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT " + COL_ID + " FROM " + TABLE_USER
                + " WHERE " + COL_MAIL + " = ?", new String[]{mail});
        boolean exists = c.moveToFirst();
        c.close();
        return exists;
    }

    public Compte login(String mail, String pwd) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM " + TABLE_USER
                        + " WHERE " + COL_MAIL + " = ? AND " + COL_PWD + " = ?",
                new String[]{mail, pwd});

        Compte u = null;
        if (c.moveToFirst()) {
            u = new Compte(
                    c.getInt(c.getColumnIndexOrThrow(COL_ID)),
                    c.getString(c.getColumnIndexOrThrow(COL_NOM)),
                    c.getString(c.getColumnIndexOrThrow(COL_TEL)),
                    c.getString(c.getColumnIndexOrThrow(COL_MAIL)),
                    c.getString(c.getColumnIndexOrThrow(COL_PWD)));
        }
        c.close();
        return u;
    }


    public void addProduct(Product p) {
        ContentValues cv = new ContentValues();
        cv.put("name", p.name);
        cv.put("price", p.price);
        cv.put("category", p.category);
        cv.put("phone", p.phone);
        cv.put("image", p.imageUri);
        cv.put("seller_id", p.sellerId);
        getWritableDatabase().insert(TABLE_PRODUCT, null, cv);
    }
    public List<Product> getProducts(String category) {
        List<Product> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        String cols = PRODUCT_COLS;
        Cursor c;
        if (category == null || category.equals("All")) {
            c = db.rawQuery("SELECT " + cols + " FROM " + TABLE_PRODUCT
                    + " ORDER BY id DESC", null);
        } else {
            c = db.rawQuery("SELECT " + cols + " FROM " + TABLE_PRODUCT
                    + " WHERE category = ? ORDER BY id DESC", new String[]{category});
        }
        while (c.moveToNext()) {
            list.add(readProduct(c));
        }
        c.close();
        return list;
    }
    public Product getProduct(int id) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT " + PRODUCT_COLS + " FROM " + TABLE_PRODUCT
                + " WHERE id = ?", new String[]{String.valueOf(id)});
        Product p = null;
        if (c.moveToFirst()) {
            p = readProduct(c);
        }
        c.close();
        return p;
    }

    public List<Product> getProductsBySeller(int sellerId, int excludeId) {
        List<Product> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT " + PRODUCT_COLS + " FROM " + TABLE_PRODUCT
                        + " WHERE seller_id = ? AND id <> ? ORDER BY id DESC",
                new String[]{String.valueOf(sellerId), String.valueOf(excludeId)});
        while (c.moveToNext()) {
            list.add(readProduct(c));
        }
        c.close();
        return list;
    }

    public String getSellerName(int sellerId) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT " + COL_NOM + " FROM " + TABLE_USER
                + " WHERE " + COL_ID + " = ?", new String[]{String.valueOf(sellerId)});
        String name = null;
        if (c.moveToFirst()) {
            name = c.getString(0);
        }
        c.close();
        return name;
    }

    private static final String PRODUCT_COLS =
            "id, name, price, category, phone, image, seller_id";

    private Product readProduct(Cursor c) {
        return new Product(
                c.getInt(0), c.getString(1), c.getDouble(2),
                c.getString(3), c.getString(4), c.getString(5), c.getInt(6));
    }
}
