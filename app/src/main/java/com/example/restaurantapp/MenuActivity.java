package com.example.restaurantapp;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MenuActivity extends AppCompatActivity {
    private RecyclerView menuRecyclerView;
    private MenuAdapter menuAdapter;
    private List<menuitem> menuItemList;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.menu);
        Button buttonVegSoup = findViewById(R.id.button2);
        Button buttonVegSnacksDry = findViewById(R.id.button3);
        Button buttonVegGravy = findViewById(R.id.button5);
        Button buttonVegNoodles = findViewById(R.id.button6);
        Button buttonVegRice = findViewById(R.id.button7);

        Button buttonChickenRice = findViewById(R.id.button10);

        Button buttonNonVegSoup = findViewById(R.id.button15);
        Button buttonChickenSnacksDry = findViewById(R.id.button16);


        // Set OnClickListener for each button
        buttonVegSoup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MenuActivity.this, VegsoupActivity.class);
                startActivity(intent); // Start the MenuActivity
                finish();
            }
        });

        buttonVegSnacksDry.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openActivity(VegsnacksActivity.class);
            }
        });

        buttonVegGravy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openActivity(VeggravyActivity.class);
            }
        });

        buttonVegNoodles.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openActivity(VegnoodlesActivity.class);
            }
        });

        buttonVegRice.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openActivity(VegriceActivity.class);
            }
        });



        buttonChickenRice.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openActivity(ChickenriceActivity.class);
            }
        });



        buttonNonVegSoup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openActivity(NonvegsoupActivity.class);
            }
        });

        buttonChickenSnacksDry.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openActivity(ChickensnacksActivity.class);
            }
        });



    }
    private void openActivity(Class<?> activityClass) {
        Intent intent = new Intent(MenuActivity.this, activityClass);
        startActivity(intent);
    }
}
