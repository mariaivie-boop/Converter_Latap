package com.jfdimarzio.converter_latap;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        EditText grams;
        Button converter;
        TextView result;

        grams = findViewById(R.id.edtgrams);
        converter = findViewById(R.id.btncon);
        result = findViewById(R.id.tvresult);

        converter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String gramsText = grams.getText().toString();

                if (!gramsText.isEmpty()){
                    double grams = Double.parseDouble(gramsText);
                    double kilograms = grams / 1000;

                    result.setText("The " + grams + " grams is equal to " + kilograms + " kg."
                    );

                }
                else {
                    result.setText("Please enter a value in grams.");
                }
            }
        });
    }
}