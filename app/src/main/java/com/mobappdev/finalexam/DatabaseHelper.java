package com.mobappdev.finalexam;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "ShopApp.db";
    private static final int DATABASE_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // 1. Customers table
        db.execSQL("CREATE TABLE customers (" +
                "email TEXT PRIMARY KEY, " +
                "password TEXT)");

        // 2. Products table
        db.execSQL("CREATE TABLE products (" +
                "productId TEXT PRIMARY KEY, " +
                "productName TEXT, " +
                "productType TEXT, " +
                "price REAL)");

        // 3. Wishlists table (linked to userEmail)
        db.execSQL("CREATE TABLE wishlists (" +
                "wishlistId TEXT PRIMARY KEY, " +
                "userEmail TEXT, " +
                "productId TEXT, " +
                "productName TEXT, " +
                "productType TEXT, " +
                "price REAL)");

        // Insert sample products immediately
        db.execSQL("INSERT INTO products VALUES ('P01', 'Wireless Mouse', 'gadget', 5000)");
        db.execSQL("INSERT INTO products VALUES ('P02', 'Mechanical Keyboard', 'gadget', 85000)");
        db.execSQL("INSERT INTO products VALUES ('P03', 'Notebook', 'stationery', 2500)");
        db.execSQL("INSERT INTO products VALUES ('P04', 'Smart Watch', 'gadget', 150000)");
        db.execSQL("INSERT INTO products VALUES ('P05', 'USB-C Cable', 'gadget', 9500)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS customers");
        db.execSQL("DROP TABLE IF EXISTS products");
        db.execSQL("DROP TABLE IF EXISTS wishlists");
        onCreate(db);
    }

    // Register customer
    public boolean registerCustomer(String email, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("email", email);
        values.put("password", password);
        long result = db.insert("customers", null, values);
        return result != -1;
    }

    // Login customer
    public boolean loginCustomer(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT * FROM customers WHERE email = ? AND password = ?",
                new String[]{email, password}
        );
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    // Search products with custom criteria (name, type, minPrice, maxPrice)
    public List<ProductModel> searchProducts(String name, String type, double minPrice, double maxPrice) {
        List<ProductModel> productList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String query = "SELECT * FROM products WHERE price >= ? AND price <= ?";
        List<String> args = new ArrayList<>();
        args.add(String.valueOf(minPrice));
        args.add(String.valueOf(maxPrice));

        if (!TextUtils.isEmpty(name)) {
            query += " AND LOWER(productName) LIKE ?";
            args.add("%" + name.toLowerCase() + "%");
        }
        if (!TextUtils.isEmpty(type)) {
            query += " AND LOWER(productType) = ?";
            args.add(type.toLowerCase());
        }

        Cursor cursor = db.rawQuery(query, args.toArray(new String[0]));
        if (cursor.moveToFirst()) {
            do {
                ProductModel product = new ProductModel(
                        cursor.getString(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getDouble(3)
                );
                productList.add(product);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return productList;
    }

    // Add product to user's wishlist
    public boolean addToWishlist(String userEmail, ProductModel product) {
        SQLiteDatabase db = this.getWritableDatabase();
        String wishlistId = userEmail + "_" + product.getProductId();

        ContentValues values = new ContentValues();
        values.put("wishlistId", wishlistId);
        values.put("userEmail", userEmail);
        values.put("productId", product.getProductId());
        values.put("productName", product.getProductName());
        values.put("productType", product.getProductType());
        values.put("price", product.getPrice());

        long result = db.insertWithOnConflict("wishlists", null, values, SQLiteDatabase.CONFLICT_REPLACE);
        return result != -1;
    }

    // Get wishlist per user
    public List<WishlistModel> getWishlistByUser(String userEmail) {
        List<WishlistModel> wishlist = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM wishlists WHERE userEmail = ?",
                new String[]{userEmail}
        );

        if (cursor.moveToFirst()) {
            do {
                WishlistModel item = new WishlistModel(
                        cursor.getString(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getString(4),
                        cursor.getDouble(5)
                );
                wishlist.add(item);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return wishlist;
    }
}