package com.example.restaurantapp;

import android.annotation.SuppressLint;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class HomeActivity extends AppCompatActivity {
    private ViewPager2 viewPager;
    private Handler handler = new Handler();
    private Runnable runnable;
  private TextView textView;
    private RecyclerView recyclerView1, recyclerView2;
    private FoodAdapter foodAdapter1, foodAdapter2;
    private List<FoodItem> foodList1, foodList2;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Initialize ViewPager2 for Image Slider
        viewPager = findViewById(R.id.viewPager);
        List<Integer> images = Arrays.asList(
                R.drawable.fried,
                R.drawable.chiken,
                R.drawable.noodles
        );
        ImageSliderAdapter imageSliderAdapter = new ImageSliderAdapter(images);
        viewPager.setAdapter(imageSliderAdapter);

        // Auto-slide feature
        runnable = new Runnable() {
            @Override
            public void run() {
                int nextItem = (viewPager.getCurrentItem() + 1) % images.size();
                viewPager.setCurrentItem(nextItem, true);
                handler.postDelayed(this, 3000); // Change every 3 seconds
            }
        };
        handler.postDelayed(runnable, 3000);

        // Initialize First RecyclerView
        recyclerView1 = findViewById(R.id.recyclerView1);
        recyclerView1.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));

        foodList1 = new ArrayList<>();
        foodList1.add(new FoodItem(R.drawable.chillipotato, "Chilli Potato", "Rs 80", "40% OFF"));
        foodList1.add(new FoodItem(R.drawable.manchurian, "Manchurian", "Rs 80", "20% OFF"));
        foodList1.add(new FoodItem(R.drawable.paneer65, "Paneer 65", "Rs 120", "30% OFF"));
        foodList1.add(new FoodItem(R.drawable.fingerchips, "Finger Chips", "Rs 90", "10% OFF"));

        foodAdapter1 = new FoodAdapter(foodList1);
        recyclerView1.setAdapter(foodAdapter1);

        // Initialize Second RecyclerView
        recyclerView2 = findViewById(R.id.recyclerView2);
        recyclerView2.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));

        foodList2 = new ArrayList<>();
        foodList2.add(new FoodItem(R.drawable.chiken, "Chiken Chilli", "Rs 150", "15% OFF"));
        foodList2.add(new FoodItem(R.drawable.manchaw, "Chicken Manchau Soup", "Rs 50", "10% OFF"));
        foodList2.add(new FoodItem(R.drawable.egg, "Egg Fried Rice", "Rs 90", "25% OFF"));
        foodList2.add(new FoodItem(R.drawable.chickenfried, "Chicken Fried Rice", "Rs 100", "5% OFF"));

        foodAdapter2 = new FoodAdapter(foodList2);
        recyclerView2.setAdapter(foodAdapter2);
        textView = findViewById(R.id.textview);

        // Set OnClickListener on TextView
        textView.setOnClickListener(v -> {
            // Create an Intent to open MenuActivity
            Intent intent = new Intent(HomeActivity.this, MenuActivity.class);
            startActivity(intent); // Start the MenuActivity
            finish(); // Optionally finish HomeActivity if you don't want it to stay in the back stack
        });

    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(runnable);
    }
}
