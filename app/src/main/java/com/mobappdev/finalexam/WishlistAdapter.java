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

public class WishlistAdapter extends ArrayAdapter<WishlistModel> {
    public WishlistAdapter(Context context, List<WishlistModel> wishlists) {
        super(context, 0, wishlists);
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

        WishlistModel item = getItem(position);
        if (item != null) {
            txtProductName.setText(item.getProductName());
            txtProductType.setText(item.getProductType());
            txtProductPrice.setText(String.valueOf(item.getPrice()));
        }
        return convertView;
    }
}