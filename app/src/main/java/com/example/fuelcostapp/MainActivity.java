
package com.example.fuelcostapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etSource, etDestination, etDistance;
    CheckBox cbBike, cbCar, cbBus;
    TextView tvMileage, tvFuelLitres, tvFuelCost;
    Button btnCalculate;

    float mileage = 0;
    final float FUEL_PRICE = 100.0f; // ₹ per litre (you can change)

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etSource = findViewById(R.id.etSource);
        etDestination = findViewById(R.id.etDestination);
        etDistance = findViewById(R.id.etDistance);

        cbBike = findViewById(R.id.cbBike);
        cbCar = findViewById(R.id.cbCar);
        cbBus = findViewById(R.id.cbBus);

        tvMileage = findViewById(R.id.tvMileage);
        tvFuelLitres = findViewById(R.id.tvFuelLitres);
        tvFuelCost = findViewById(R.id.tvFuelCost);

        btnCalculate = findViewById(R.id.btnCalculate);

        // Only one checkbox at a time
        cbBike.setOnClickListener(v -> {
            if (cbBike.isChecked()) {
                cbCar.setChecked(false);
                cbBus.setChecked(false);
                mileage = 40; // Bike mileage
                tvMileage.setText("Mileage: 40 km/litre");
            }
        });

        cbCar.setOnClickListener(v -> {
            if (cbCar.isChecked()) {
                cbBike.setChecked(false);
                cbBus.setChecked(false);
                mileage = 15; // Car mileage
                tvMileage.setText("Mileage: 15 km/litre");
            }
        });

        cbBus.setOnClickListener(v -> {
            if (cbBus.isChecked()) {
                cbBike.setChecked(false);
                cbCar.setChecked(false);
                mileage = 8; // Bus mileage
                tvMileage.setText("Mileage: 8 km/litre");
            }
        });

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String distanceText = etDistance.getText().toString();

                if (distanceText.isEmpty()) {
                    Toast.makeText(MainActivity.this,
                            "Enter distance", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (mileage == 0) {
                    Toast.makeText(MainActivity.this,
                            "Select a vehicle", Toast.LENGTH_SHORT).show();
                    return;
                }

                float distance = Float.parseFloat(distanceText);

                // Fuel required = Distance / Mileage
                float fuelLitres = distance / mileage;

                // Fuel cost = Fuel litres * Price per litre
                float fuelCost = fuelLitres * FUEL_PRICE;

                tvFuelLitres.setText("Fuel Required (Litres): " +
                        String.format("%.2f", fuelLitres));

                tvFuelCost.setText("Fuel Cost (₹): " +
                        String.format("%.2f", fuelCost));
            }
        });
    }
}
