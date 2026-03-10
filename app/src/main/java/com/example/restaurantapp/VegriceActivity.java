package com.example.restaurantapp;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class VegriceActivity extends AppCompatActivity {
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
        menuList.add(new menuitem("Veg fried Rice", "Rs 60.00", R.drawable.fried));
        menuList.add(new menuitem("Veg Schezwan Fried Rice", "Rs 69.00", R.drawable.schezwanfriedrice5));

        menuList.add(new menuitem("Veg Manchurian Fried Rice", "Rs 79.00", R.drawable.machurianfried));
        menuList.add(new menuitem("Veg Paneer Fried Rice", "Rs 89.00", R.drawable.paneerfried));


        adapter = new MenuAdapter(this, menuList, R.layout.menu_item_layout);
        recyclerView.setAdapter(adapter);
    }
}
