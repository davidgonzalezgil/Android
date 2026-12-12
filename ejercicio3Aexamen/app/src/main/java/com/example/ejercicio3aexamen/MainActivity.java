package com.example.ejercicio3aexamen;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText editTextGalones;
    private EditText editTextPintas;
    private Button button;
    private TextView resultado;

    private final ActivityResultLauncher<Intent> launcherSecondActivity =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    double litros = result.getData().getDoubleExtra("resultado", 0.0);
                    resultado.setText(String.format(Locale.US, "resultado: %.4f litros", litros));
                }
            });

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

        editTextGalones = findViewById(R.id.editTextNumber);
        editTextPintas = findViewById(R.id.editTextNumber2);
        button = findViewById(R.id.button);
        resultado = findViewById(R.id.resultado);

        button.setOnClickListener(view -> {
            String strGalones = editTextGalones.getText().toString().trim();
            String strPintas = editTextPintas.getText().toString().trim();

            int galones = strGalones.isEmpty() ? 0 : Integer.parseInt(strGalones);
            int pintas = strPintas.isEmpty() ? 0 : Integer.parseInt(strPintas);

            // que las pintas no superen 7
            if (pintas >= 8) {
                Toast.makeText(this, "las pintas no pueden superar 7", Toast.LENGTH_LONG).show();
                return;
            }

            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra("galones", galones);
            intent.putExtra("pintas", pintas);

            launcherSecondActivity.launch(intent);
        });
    }
}