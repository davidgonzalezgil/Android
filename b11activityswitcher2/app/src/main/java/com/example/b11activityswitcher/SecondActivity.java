package com.example.b11activityswitcher;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SecondActivity extends AppCompatActivity {

    private TextView textView3;
    private TextView textView4;
    private Button button;

    // Variables para guardar los galones y las pintas que llegan de MainActivity
    private int galeones = 0;
    private int pintas = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        textView3 = findViewById(R.id.textView3);
        textView4 = findViewById(R.id.textView4);
        button = findViewById(R.id.button);

        // 1. RECIBIMOS LOS DATOS CON LOS MISMOS NOMBRES QUE EN MAINACTIVITY
        Intent intent = getIntent();
        if (intent != null) {
            galeones = intent.getIntExtra("galeones", 0);
            pintas = intent.getIntExtra("pintas", 0);

            // Mostramos los galones y las pintas en pantalla
            textView3.setText(String.valueOf(galeones));
            textView4.setText(String.valueOf(pintas));
        }

        // 2. CALCULAMOS LOS LITROS Y DEVOLVEMOS EL RESULTADO
        button.setOnClickListener(v -> {
            // Conversión sistema imperial (1 galón = 4.54609 litros | 1 pinta = 0.56826125 litros)
            // *Nota: Si tu ejercicio pide galones estadounidenses (US), cambia 4.54609 por 3.78541 y 0.56826125 por 0.473176
            double litros = (galeones * 4.54609) + (pintas * 0.56826125);

            // Creamos el paquete de vuelta con el nombre "resultado" y tipo double
            Intent resultIntent = new Intent();
            resultIntent.putExtra("resultado", litros);
            setResult(RESULT_OK, resultIntent);

            // Cerramos esta pantalla para volver a MainActivity
            finish();
        });
    }
}