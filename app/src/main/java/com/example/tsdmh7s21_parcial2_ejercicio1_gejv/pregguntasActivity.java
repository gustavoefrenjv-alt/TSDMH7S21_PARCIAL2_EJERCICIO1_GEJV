package com.example.tsdmh7s21_parcial2_ejercicio1_gejv;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class pregguntasActivity extends AppCompatActivity {

    RadioButton p2r1,p2r2,p2r3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_pregguntas);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        p2r1 = findViewById(R.id.p2r1);
        p2r2 = findViewById(R.id.p2r2);
        p2r3 = findViewById(R.id.p2r3);

        p2r1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (p2r1.isChecked())
                    Toast.makeText(pregguntasActivity.this, "selecciono hombre", Toast.LENGTH_SHORT).show();
            }
        });
    }
    public void  verificarespuesta(View v){
        if (v.getId() == R.id.p2r2) {
            Toast.makeText(this, "selecciono mujer", Toast.LENGTH_SHORT).show();
        }else if (v.getId() == R.id.p2r3) {
            Toast.makeText(this, "selecciono otro", Toast.LENGTH_SHORT).show();
        }else if (v.getId() == R.id.p2btn_1) {
            Intent intent = new Intent(this,dezplasaActivity.class);
            startActivity(intent);
            finish();
        }
        }
    }
