package com.mobappdev.finalexam;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

public class SearchActivity extends AppCompatActivity {
    EditText txtSearchName, txtSearchType, txtMinPrice, txtMaxPrice;
    Button btnSearch, btnViewWishlist;
    ListView listProducts;
    DatabaseHelper db;
    String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        userEmail = getIntent().getStringExtra("userEmail");
        txtSearchName = findViewById(R.id.txtSearchName);
        txtSearchType = findViewById(R.id.txtSearchType);
        txtMinPrice = findViewById(R.id.txtMinPrice);
        txtMaxPrice = findViewById(R.id.txtMaxPrice);
        btnSearch = findViewById(R.id.btnSearch);
        btnViewWishlist = findViewById(R.id.btnViewWishlist);
        listProducts = findViewById(R.id.listProducts);
        db = new DatabaseHelper(this);

        loadProducts();

        btnSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loadProducts();
            }
        });

        btnViewWishlist.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SearchActivity.this, WishlistActivity.class);
                intent.putExtra("userEmail", userEmail);
                startActivity(intent);
            }
        });

        listProducts.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                ProductModel product = (ProductModel) parent.getItemAtPosition(position);
                if (db.addToWishlist(userEmail, product)) {
                    Toast.makeText(SearchActivity.this, "Added to Wishlist", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void loadProducts() {
        String name = txtSearchName.getText().toString().trim();
        String type = txtSearchType.getText().toString().trim();
        String minStr = txtMinPrice.getText().toString().trim();
        String maxStr = txtMaxPrice.getText().toString().trim();

        double minPrice = TextUtils.isEmpty(minStr) ? 0 : Double.parseDouble(minStr);
        double maxPrice = TextUtils.isEmpty(maxStr) ? Double.MAX_VALUE : Double.parseDouble(maxStr);

        List<ProductModel> list = db.searchProducts(name, type, minPrice, maxPrice);
        listProducts.setAdapter(new ProductAdapter(this, list));
    }
}