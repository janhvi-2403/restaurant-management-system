package com.example.restaurantapp;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class ChickensnacksActivity extends AppCompatActivity {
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
        menuList.add(new menuitem("Chicken Chili  Dry", "Rs 109.00", R.drawable.chiken));
        menuList.add(new menuitem("Chicken Lollipop", "Rs 109.00", R.drawable.lollipop));

        menuList.add(new menuitem("Chicken 65 Dry", "Rs 129.00", R.drawable.chicken65));
        menuList.add(new menuitem("Chicken Roast Dry", "Rs 109.00", R.drawable.chickenroast));


        adapter = new MenuAdapter(this, menuList, R.layout.menu_item_layout);
        recyclerView.setAdapter(adapter);
    }
}
