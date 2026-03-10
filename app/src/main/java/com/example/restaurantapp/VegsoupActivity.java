package com.example.restaurantapp;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class VegsoupActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private MenuAdapter adapter;
    private List<menuitem> menuList; // Renamed from menuitem to MenuItem

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vegsoup); // Fixed layout

        recyclerView = findViewById(R.id.menuRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setNestedScrollingEnabled(false); // Fixed scrolling issue

        menuList = new ArrayList<>();
        menuList.add(new menuitem("Veg Manchow Soup", "Rs 70.00", R.drawable.manchaw));
        menuList.add(new menuitem("Veg Manchurian Soup", "Rs 80.00", R.drawable.manchurian));
        menuList.add(new menuitem("Veg Sweetcorn Soup", "Rs 110.00", R.drawable.sweetcornsoup));
        menuList.add(new menuitem("Veg Tomato Soup", "Rs 80.00", R.drawable.tomato));

        adapter = new MenuAdapter(this, menuList, R.layout.menu_item_layout);
        recyclerView.setAdapter(adapter);
    }
}
