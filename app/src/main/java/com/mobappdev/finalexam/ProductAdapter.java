package com.mobappdev.finalexam;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

public class ProductAdapter extends ArrayAdapter<ProductModel> {
    public ProductAdapter(Context context, List<ProductModel> products) {
        super(context, 0, products);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(parent.getContext()).inflate(R.layout.product_item, parent, false);
        }

        TextView txtProductName = convertView.findViewById(R.id.txtProductName);
        TextView txtProductType = convertView.findViewById(R.id.txtProductType);
        TextView txtProductPrice = convertView.findViewById(R.id.txtProductPrice);

        ProductModel product = getItem(position);
        if (product != null) {
            txtProductName.setText(product.getProductName());
            txtProductType.setText(product.getProductType());
            txtProductPrice.setText(String.valueOf(product.getPrice()));
        }
        return convertView;
    }
}