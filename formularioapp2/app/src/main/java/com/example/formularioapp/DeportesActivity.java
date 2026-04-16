package com.example.formularioapp;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class DeportesActivity extends AppCompatActivity {

    public static final String CACHE = "datosFomulario";
    private static final int MODO = Context.MODE_PRIVATE;

    SharedPreferences sharedPreferences;

    TextView tvNombre, tvEdad;
    Button btnVolver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_deportes);

        tvNombre  = findViewById(R.id.tvNombre);
        tvEdad    = findViewById(R.id.tvEdad);
        btnVolver = findViewById(R.id.btnVolver);

        sharedPreferences = getSharedPreferences(CACHE, MODO);

        String nombre = sharedPreferences.getString("nombre", "");
        String edad   = sharedPreferences.getString("edad", "");

        tvNombre.setText("Nombre: " + nombre);
        tvEdad.setText("Edad: " + edad);

        btnVolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(DeportesActivity.this, MainActivity.class);
                startActivity(i);
                finish();
            }
        });
    }
}