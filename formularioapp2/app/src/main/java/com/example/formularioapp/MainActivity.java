package com.example.formularioapp;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    public static final String CACHE = "datosFomulario";
    private static final int MODO = Context.MODE_PRIVATE;

    SharedPreferences sharedPreferences;
    SharedPreferences.Editor editor;

    EditText etNombre, etEdad;
    Spinner spinner;
    Button btnGuardar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        etNombre   = findViewById(R.id.etNombre);
        etEdad     = findViewById(R.id.etEdad);
        spinner    = findViewById(R.id.spinner);
        btnGuardar = findViewById(R.id.btnGuardar);

        sharedPreferences = getSharedPreferences(CACHE, MODO);
        editor = sharedPreferences.edit();

        String[] categorias = {"Deportes", "Musica", "Cine"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                categorias
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nombre    = etNombre.getText().toString();
                String edad      = etEdad.getText().toString();
                String categoria = spinner.getSelectedItem().toString();

                if (nombre.isEmpty() || edad.isEmpty()) {
                    Toast.makeText(MainActivity.this,
                            "Los campos deben estar llenos", Toast.LENGTH_LONG).show();
                } else {
                    editor.putString("nombre", nombre);
                    editor.putString("edad", edad);
                    editor.putString("categoria", categoria);
                    editor.commit();

                    Intent i;
                    if (categoria.equals("Deportes")) {
                        i = new Intent(MainActivity.this, DeportesActivity.class);
                    } else if (categoria.equals("Musica")) {
                        i = new Intent(MainActivity.this, MusicaActivity.class);
                    } else {
                        i = new Intent(MainActivity.this, CineActivity.class);
                    }
                    startActivity(i);
                }
            }
        });
    }
}