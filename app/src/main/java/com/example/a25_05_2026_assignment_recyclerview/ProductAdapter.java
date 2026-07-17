package com.example.a25_05_2026_assignment_recyclerview;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolder> {

    Context context;
    ArrayList<Product> products;

    public ProductAdapter(Context context, ArrayList<Product> products) {
        this.context = context;
        this.products = products;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.product_item,
                        parent,false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position) {

        Product product = products.get(position);

        holder.txtName.setText(product.getName());
        holder.txtPrice.setText("₹" + product.getPrice());
        holder.imageView.setImageResource(product.getImage());

        holder.itemView.setOnClickListener(v -> {

            Intent intent =
                    new Intent(context,
                            ProductDetailsActivity.class);

            intent.putExtra("name",
                    product.getName());

            intent.putExtra("description",
                    product.getDescription());

            intent.putExtra("price",
                    product.getPrice());

            intent.putExtra("image",
                    product.getImage());

            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return products.size();
    }

    public static class ViewHolder
            extends RecyclerView.ViewHolder {

        ImageView imageView;
        TextView txtName, txtPrice;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            imageView =
                    itemView.findViewById(R.id.imageProduct);

            txtName =
                    itemView.findViewById(R.id.txtName);

            txtPrice =
                    itemView.findViewById(R.id.txtPrice);
        }
    }
}