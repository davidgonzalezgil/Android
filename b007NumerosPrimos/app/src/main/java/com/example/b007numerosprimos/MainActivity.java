package com.example.b007numerosprimos;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Button etCalcular;
    private EditText etTexto;
    private TextView etResultado;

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

        etCalcular = findViewById(R.id.btnCalcular);
        etTexto = findViewById(R.id.etOrdinal);
        etResultado = findViewById(R.id.tvResultado);

        etCalcular.setOnClickListener((v) -> {
            int posicion = Integer.parseInt(etTexto.getText().toString());
            if (posicion <= 0 || posicion > 1000) {
                Toast.makeText(this, "El número debe ser entre 1 y 1000", Toast.LENGTH_SHORT).show();
            } else {
                int primoEncontrado = obtenerEnesimoPrimo(posicion);
                etResultado.setText("El primo nº " + posicion + " es: " + primoEncontrado);
            }
        });
    }
    public static int obtenerEnesimoPrimo(int n) {
        int contador = 0;
        int numero = 2;

        while (true) {
            if (esPrimo(numero)) {
                contador++;
                if (contador == n) {
                    return numero;
                }
            }
            numero++;
        }
    }
    public static boolean esPrimo(int numero) {
        if (numero <= 1) {
            return false;
        }
        for (int i = 2; i * i <= numero; i++) {
            if (numero % i == 0) {
                return false;
            }
        }
        return true;
    }
}