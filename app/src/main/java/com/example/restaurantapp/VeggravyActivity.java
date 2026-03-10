package com.example.restaurantapp;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class VeggravyActivity extends AppCompatActivity {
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
        menuList.add(new menuitem("Veg Manchurian gravy", "Rs 80.00", R.drawable.manchurian));
        menuList.add(new menuitem("Veg  paneer chilli gravy", "Rs 80.00", R.drawable.paneergravy));


        adapter = new MenuAdapter(this, menuList, R.layout.menu_item_layout);
        recyclerView.setAdapter(adapter);
    }
}
