package com.example.quiz1;

import androidx.appcompat.app.AppCompatActivity;
import android.content.*;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

public class MainActivity extends AppCompatActivity {

    public static final String dataUserCache= "dataUser";
    private static final int modo_private = Context.MODE_PRIVATE;

    SharedPreferences sharedPreferences;
    SharedPreferences.Editor editor;

    EditText edtNombre, edtEdad;
    Spinner spCategoria;
    Button btnGuardar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        sharedPreferences = getSharedPreferences(dataUserCache,modo_private);
        editor = sharedPreferences.edit();

        edtNombre = findViewById(R.id.edtNombre);
        edtEdad = findViewById(R.id.edtEdad);
        spCategoria = findViewById(R.id.spCategoria);
        btnGuardar = findViewById(R.id.btnGuardar);

        String[] opciones = {"Deportes","Categoria 2","Categoria 3"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, opciones);
        spCategoria.setAdapter(adapter);

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (edtNombre.getText().toString().isEmpty() ||
                        edtEdad.getText().toString().isEmpty()){

                    Toast.makeText(MainActivity.this,"llenar campos",Toast.LENGTH_LONG).show();

                }else{

                    String categoria = spCategoria.getSelectedItem().toString();

                    editor.putString("nombre",edtNombre.getText().toString());
                    editor.putString("edad",edtEdad.getText().toString());
                    editor.putString("categoria",categoria);
                    editor.commit();

                    if (categoria.equals("Deportes")){
                        startActivity(new Intent(MainActivity.this,DeportesActivity.class));
                    }else if (categoria.equals("Categoria 2")){
                        startActivity(new Intent(MainActivity.this,Cat2Activity.class));
                    }else{
                        startActivity(new Intent(MainActivity.this,Cat3Activity.class));
                    }
                }
            }
        });
    }
}