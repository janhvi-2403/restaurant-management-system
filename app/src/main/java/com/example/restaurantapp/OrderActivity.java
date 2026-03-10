package com.example.restaurantapp;

import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Color;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;

public class OrderActivity extends AppCompatActivity {
    EditText etUserName, etPhoneNumber, etDishName, etNumberOfPlates;
    Spinner spinnerTableNumber, spinnerSize;
    TextView tvTotalPrice;
    Button btnConfirmOrder;
    String selectedTable = "", selectedSize = "";
    double originalPrice = 0.0; // Variable to store the original dish price

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order);

        etUserName = findViewById(R.id.etUserName);
        etPhoneNumber = findViewById(R.id.etPhoneNumber);
        etDishName = findViewById(R.id.etDishName);
        etNumberOfPlates = findViewById(R.id.etNoOfPlates);
        tvTotalPrice = findViewById(R.id.tvTotalPrice);
        btnConfirmOrder = findViewById(R.id.btnConfirmOrder);
        spinnerTableNumber = findViewById(R.id.spinnerTableNumber);
        spinnerSize = findViewById(R.id.spinnerSize);

        // Set up Spinner for Table Number
        String[] tableNumbers = {"Select Table", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10"};
        ArrayAdapter<String> tableAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, tableNumbers);
        tableAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerTableNumber.setAdapter(tableAdapter);

        // Spinner item selection listener for Table Number
        spinnerTableNumber.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position > 0) {
                    selectedTable = parent.getItemAtPosition(position).toString();
                    view.setBackgroundColor(Color.WHITE);  // Make background white
                    ((TextView) view).setTextColor(Color.BLACK);  // Change text color to black
                } else {
                    selectedTable = "";
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // Set up Spinner for Size (Half/Full)
        String[] sizeOptions = {"Select Size", "Half", "Full"};
        ArrayAdapter<String> sizeAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, sizeOptions);
        sizeAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSize.setAdapter(sizeAdapter);

        // Spinner item selection listener for Size

        // Set Dish Name and Price from Intent
        Intent intent = getIntent();
        String dishName = intent.getStringExtra("itemName");
        String dishPrice = intent.getStringExtra("itemPrice");

        if (dishName != null) {
            etDishName.setText(dishName);
        }

        if (dishPrice != null) {
            // Initialize the original price from the passed value
            try {
                // Remove "Rs " from the price string before parsing
                String dishPriceStr = dishPrice.replace("Rs ", "").trim();
                originalPrice = Double.parseDouble(dishPriceStr);
                tvTotalPrice.setText("Total Price: Rs " + originalPrice); // Set the initial price
            } catch (NumberFormatException e) {
                Log.e("OrderActivity", "Error parsing dish price", e);
                originalPrice = 0.0; // Set a default value in case of error
                tvTotalPrice.setText("Total Price: Rs " + originalPrice); // Display Rs 0.00
            }
        }

        // Adjust price when size is selected
        spinnerSize.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position > 0) {
                    selectedSize = parent.getItemAtPosition(position).toString();
                    view.setBackgroundColor(Color.WHITE);  // Make background white
                    ((TextView) view).setTextColor(Color.BLACK);  // Change text color to black
                    adjustPriceBasedOnSize(); // Adjust the price based on size selected
                } else {
                    selectedSize = "";
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                selectedSize = "";
            }
        });

        // Confirm Order Button Click
        btnConfirmOrder.setOnClickListener(v -> sendOrderData());

    }
    private void adjustPriceBasedOnSize() {
        double currentPrice;

        // If "Full" is selected, add Rs 50 to the original price
        if ("Full".equals(selectedSize)) {
            currentPrice = originalPrice + 50.0;
        } else {
            // If "Half" is selected or nothing selected, show the original price
            currentPrice = originalPrice;
        }

        // Update the TextView with the new total price
        tvTotalPrice.setText("Total Price: Rs " + currentPrice);
    }

    private void sendOrderData() {
        String userName = etUserName.getText().toString().trim();
        String phoneNumber = etPhoneNumber.getText().toString().trim();
        String dishName = etDishName.getText().toString().trim();
        String numberOfPlates = etNumberOfPlates.getText().toString().trim();
        String totalPriceStr = tvTotalPrice.getText().toString().replace("Total Price: Rs ", "").trim();

        if (userName.isEmpty() || phoneNumber.isEmpty() || dishName.isEmpty() || selectedTable.isEmpty() ||
                numberOfPlates.isEmpty() || selectedSize.isEmpty() || totalPriceStr.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        // Send data to PHP script
        new PlaceOrderTask().execute(userName, phoneNumber, dishName, selectedTable, selectedSize, numberOfPlates, totalPriceStr);
    }

    private class PlaceOrderTask extends AsyncTask<String, Void, String> {
        ProgressDialog progressDialog;

        @Override
        protected void onPreExecute() {
            super.onPreExecute();
            progressDialog = new ProgressDialog(OrderActivity.this);
            progressDialog.setMessage("Placing Order...");
            progressDialog.setCancelable(false);
            progressDialog.show();
        }

        @Override
        protected String doInBackground(String... params) {
            try {
                // URL of your PHP script
                URL url = new URL("http://192.168.0.100/insert_order.php");
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("POST");
                conn.setDoOutput(true);

                // Create POST data
                String postData = "userName=" + URLEncoder.encode(params[0], "UTF-8") +
                        "&phoneNumber=" + URLEncoder.encode(params[1], "UTF-8") +
                        "&dishName=" + URLEncoder.encode(params[2], "UTF-8") +
                        "&tableNumber=" + URLEncoder.encode(params[3], "UTF-8") +
                        "&size=" + URLEncoder.encode(params[4], "UTF-8") +
                        "&numberOfPlates=" + URLEncoder.encode(params[5], "UTF-8") +
                        "&totalPrice=" + URLEncoder.encode(params[6], "UTF-8");

                // Send POST data
                OutputStream os = conn.getOutputStream();
                BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(os, "UTF-8"));
                writer.write(postData);
                writer.flush();
                writer.close();
                os.close();

                // Get response from server
                int responseCode = conn.getResponseCode();
                if (responseCode == HttpURLConnection.HTTP_OK) {
                    // Read server response
                    StringBuilder response = new StringBuilder();
                    String line;
                    BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                    while ((line = reader.readLine()) != null) {
                        response.append(line);
                    }
                    reader.close();
                    return response.toString();
                } else {
                    return "error: HTTP " + responseCode;
                }
            } catch (Exception e) {
                Log.e("OrderActivity", "Error in order submission", e);
                return "error: " + e.getMessage();
            }
        }

        @Override
        protected void onPostExecute(String result) {
            super.onPostExecute(result);
            progressDialog.dismiss();

            if (result.contains("success")) {
                Toast.makeText(OrderActivity.this, "Order placed successfully!", Toast.LENGTH_SHORT).show();
                // Clear fields after successful order
                etUserName.setText("");
                etPhoneNumber.setText("");
                etNumberOfPlates.setText("");  // Clear the number of plates field
                spinnerTableNumber.setSelection(0);
                spinnerSize.setSelection(0);  // Clear the size selection
                tvTotalPrice.setText("Total Price: Rs 0.00");
            } else {
                Toast.makeText(OrderActivity.this, "Order failed: " + result, Toast.LENGTH_SHORT).show();
            }
        }
    }
}
