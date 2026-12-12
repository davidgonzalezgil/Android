package com.example.ejercicio3aexamen;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

public class SecondActivity extends AppCompatActivity {

    TextView textViewGalones;
    TextView textViewPintas;
    TextView textViewResultado;
    Button convertir;
    Button regresar;

    int galones = 0;
    int pintas = 0;
    double resultado = 0.0;
    boolean convertido = false;

    private static final double FACTOR_GALON = 4.5461;
    private static final double FACTOR_PINTA = 0.5863;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.second_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        textViewGalones = findViewById(R.id.textView3);
        textViewPintas = findViewById(R.id.textView4);
        textViewResultado = findViewById(R.id.tvSumar);
        convertir = findViewById(R.id.convertir);
        regresar = findViewById(R.id.regresar);

        Intent intent = getIntent();
        if (intent != null) {
            galones = intent.getIntExtra("galones", 0);
            pintas = intent.getIntExtra("pintas", 0);

            textViewGalones.setText(galones + " galones");
            textViewPintas.setText(pintas + " pintas");
        }

        convertir.setOnClickListener(v -> {
            resultado = (galones * FACTOR_GALON) + (pintas * FACTOR_PINTA);
            convertido = true;
            textViewResultado.setText(String.format(Locale.US, "%.4f litros", resultado));
        });

        regresar.setOnClickListener(v -> {
            if (!convertido) {
                resultado = (galones * FACTOR_GALON) + (pintas * FACTOR_PINTA);
            }
            Intent resultIntent = new Intent();
            resultIntent.putExtra("resultado", resultado);
            setResult(RESULT_OK, resultIntent);
            finish();
        });
    }
}