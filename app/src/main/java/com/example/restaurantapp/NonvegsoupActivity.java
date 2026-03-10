package com.example.restaurantapp;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class NonvegsoupActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private MenuAdapter adapter;
    private List<menuitem> menuList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vegsoup);

        recyclerView = findViewById(R.id.menuRecyclerView);
        recyclerView = findViewById(R.id.menuRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        menuList = new ArrayList<>();
        menuList.add(new menuitem("Chicken Manchau Soup", "Rs 79.00", R.drawable.chickenmanchau));
        menuList.add(new menuitem("Chicken Lang Fang Soup ", "Rs 79.00", R.drawable.chickenlangfang));

        menuList.add(new menuitem("Chicken Clear Soup", "Rs 89.00", R.drawable.chickenclear));
        menuList.add(new menuitem("chicken Noodles Soup ", "Rs 89.00", R.drawable.chickennoodles));


        adapter = new MenuAdapter(this, menuList, R.layout.menu_item_layout);
        recyclerView.setAdapter(adapter);
    }
}
