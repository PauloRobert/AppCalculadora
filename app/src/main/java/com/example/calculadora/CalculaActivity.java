package com.example.calculadora;

import android.content.Intent;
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

public class CalculaActivity extends AppCompatActivity implements View.OnClickListener {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_calcula);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btVoltar = findViewById(R.id.btVoltar);
        btVoltar.setOnClickListener(this);

        Button btCalcular = findViewById(R.id.btCalcular);
        btCalcular.setOnClickListener(this);

        TextView tvTitulo = findViewById(R.id.tvTitulo);
        //Recebendo o valor da tela anterior
        String titulo = getIntent().getStringExtra("operacao");
        tvTitulo.setText(titulo.concat(" Números"));
    }

    @Override
    public void onClick(View view) {

        if (view.getId() == R.id.btVoltar) {
            finish();

        } else if (view.getId() == R.id.btCalcular) {

        }
    }

    private void calcular() {
        EditText etNumber1 = findViewById(R.id.etNumber1);
        EditText etNumber2 = findViewById(R.id.etNumber2);

        int n1 = Integer.parseInt(etNumber1.getText().toString());
        inte n2 = Integer.parseInt(etNumber2.getText().toString());


        TextView tvResultado = findViewById(R.id.tvResultado);
    }

}
