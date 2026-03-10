package com.example.restaurantapp;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class VegsnacksActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private MenuAdapter adapter;
    private List<menuitem> menuList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vegsoup);

        recyclerView = findViewById(R.id.menuRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        menuList = new ArrayList<>();
        menuList.add(new menuitem("Veg Manchurian Dry", "Rs 80.00", R.drawable.manchurian));
        menuList.add(new menuitem("Veg chilli Dry", "Rs 80.00", R.drawable.manchurian));
        menuList.add(new menuitem("Paneer 65  Dry", "Rs 120.00", R.drawable.paneer65));
        menuList.add(new menuitem("Veg chilli Potato Dry", "Rs 80.00", R.drawable.chillipotato));

        adapter = new MenuAdapter(this, menuList, R.layout.menu_item_layout);
        recyclerView.setAdapter(adapter);
    }
}
