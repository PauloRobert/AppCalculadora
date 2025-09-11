package com.example.calculadora;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class viagemActivity extends AppCompatActivity implements View.OnClickListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_viagem);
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
        tvTitulo.setText("Calcular Viagem");
    }

    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.btVoltar) {
            finish();
        } else if (view.getId() == R.id.btCalcular) {
            calcularViagem();
        }
    }

    private void calcularViagem() {
        EditText etDistancia = findViewById(R.id.etDistancia);
        EditText etValorLitro = findViewById(R.id.etValorLitro);
        EditText etMediaKm = findViewById(R.id.etMediaKm);

        // Pegando valores digitados
        double distancia = Double.parseDouble(etDistancia.getText().toString());
        double valorLitro = Double.parseDouble(etValorLitro.getText().toString());
        double mediaKm = Double.parseDouble(etMediaKm.getText().toString());

        // Fórmula: (distância / média) * valor do litro
        double gasto = (distancia / mediaKm) * valorLitro;

        // Mostrando resultado
        Toast.makeText(this,
                        "O gasto estimado na viagem será de R$ " + String.format("%.2f", gasto),
                        Toast.LENGTH_LONG)
                .show();

        // Limpando os campos
        etDistancia.setText("");
        etValorLitro.setText("");
        etMediaKm.setText("");
        etDistancia.requestFocus();
    }
}