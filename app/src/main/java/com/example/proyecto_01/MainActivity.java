package com.example.proyecto_01;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText numero1, numero2;
    TextView resultado;
    Button btnSuma, btnResta, btnMulti, btnDiv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        numero1 = findViewById(R.id.num01);
        numero2 = findViewById(R.id.num02);
        resultado = findViewById(R.id.resultado);
        btnSuma = findViewById(R.id.suma);
        btnResta = findViewById(R.id.resta);
        btnMulti = findViewById(R.id.multiplicacion);
        btnDiv = findViewById(R.id.division);

        btnSuma.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double variable01 = Double.parseDouble(numero1.getText().toString());
                double variable02 = Double.parseDouble(numero2.getText().toString());
                double suma = variable01 + variable02;
                String result = String.valueOf(suma);
                resultado.setText(result);
            }
        });

        btnResta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double variable01 = Double.parseDouble(numero1.getText().toString());
                double variable02 = Double.parseDouble(numero2.getText().toString());
                double resta = variable01 - variable02;
                String result = String.valueOf(resta);
                resultado.setText(result);
            }
        });

        btnMulti.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double variable01 = Double.parseDouble(numero1.getText().toString());
                double variable02 = Double.parseDouble(numero2.getText().toString());
                double multi = variable01 * variable02;
                String result = String.valueOf(multi);
                resultado.setText(result);
            }
        });

        btnDiv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double variable01 = Double.parseDouble(numero1.getText().toString());
                double variable02 = Double.parseDouble(numero2.getText().toString());
                double div = variable01 / variable02;
                String result = String.valueOf(div);
                resultado.setText(result);
            }
        });
    }
}
