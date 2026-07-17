package com.example.a25_05_2026_assignment_recyclerview;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ArrayList<Product> products;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);

        products = new ArrayList<>();

        products.add(new Product(R.drawable.phone,
                "Google Phone",
                "Google Pixel smartphone",
                55999));

        products.add(new Product(R.drawable.sansung,
                "samsung phone",
                "Latest sansung phone",
                78000));

        products.add(new Product(R.drawable.iphone,
                "Iphone",
                "Latest Iphone",
                99999));

        ProductAdapter adapter =
                new ProductAdapter(this, products);

        recyclerView.setLayoutManager(
                new LinearLayoutManager(this));

        recyclerView.setAdapter(adapter);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        if(item.getItemId()==R.id.menuCart){
            startActivity(new Intent(
                    MainActivity.this,
                    CartActivity.class));
        }

        return true;
    }
}