package com.example.restaurantapp;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class ChickenriceActivity extends AppCompatActivity {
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
        menuList.add(new menuitem("Chiken Fried Rice", "Rs 110.00", R.drawable.paneerfried));
        menuList.add(new menuitem("Chiken Schezwan fried rice", "Rs 129.00", R.drawable.schezwanfriedrice5));

        menuList.add(new menuitem("Chiken Singapoori Rice", "Rs 129.00", R.drawable.chikensingapoori));
        menuList.add(new menuitem("Egg rice", "Rs 99.00", R.drawable.egg));


        adapter = new MenuAdapter(this, menuList, R.layout.menu_item_layout);
        recyclerView.setAdapter(adapter);
    }
}
