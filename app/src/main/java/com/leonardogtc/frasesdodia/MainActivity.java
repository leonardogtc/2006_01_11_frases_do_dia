package com.leonardogtc.frasesdodia;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    String[] frases = {
            "Frase 1",
            "Frase 2",
            "Frase 3",
            "Frase 4",
            "Frase 5",
            "Frase 6",
    };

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
    }

    public void gerarFrase(View view) {
        TextView texto = findViewById(R.id.textResultado);
        int numero = new Random().nextInt(frases.length);
        texto.setText(frases[numero]);
    }

    public void exibirFrases(View view) {

        TextView texto = findViewById(R.id.textResultado);
        String textoResultado = "";

        // Lista todas as frases do array
        for (String frase : frases) {
            textoResultado += frase + "\n";
        }

        texto.setText(textoResultado);
    }
}