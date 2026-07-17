package com.example.a25_05_2026_assignment_recyclerview;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ProductDetailsActivity extends AppCompatActivity {

    ImageView imageView;
    TextView txtName, txtDescription, txtPrice;
    Button btnAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        imageView = findViewById(R.id.imageDetail);
        txtName = findViewById(R.id.txtDetailName);
        txtDescription = findViewById(R.id.txtDescription);
        txtPrice = findViewById(R.id.txtDetailPrice);
        btnAdd = findViewById(R.id.btnAddCart);

        String name =
                getIntent().getStringExtra("name");

        String description =
                getIntent().getStringExtra("description");

        double price =
                getIntent().getDoubleExtra("price",0);

        int image =
                getIntent().getIntExtra("image",0);

        imageView.setImageResource(image);
        txtName.setText(name);
        txtDescription.setText(description);
        txtPrice.setText("₹" + price);

        btnAdd.setOnClickListener(v -> {

            CartManager.cartItems.add(name);

            Toast.makeText(this,
                    "Added To Cart",
                    Toast.LENGTH_LONG).show();
        });
    }
}