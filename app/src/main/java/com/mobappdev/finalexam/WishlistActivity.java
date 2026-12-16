package com.mobappdev.finalexam;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

public class WishlistActivity extends AppCompatActivity {
    ListView listWishlist;
    TextView txtWishlistTitle;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wishlist);

        String userEmail = getIntent().getStringExtra("userEmail");
        txtWishlistTitle = findViewById(R.id.txtWishlistTitle);
        listWishlist = findViewById(R.id.listWishlist);
        db = new DatabaseHelper(this);

        txtWishlistTitle.setText("Wishlist: " + userEmail);
        List<WishlistModel> list = db.getWishlistByUser(userEmail);
        listWishlist.setAdapter(new WishlistAdapter(this, list));
    }
}