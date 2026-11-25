package com.example.pizzeria;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.text.NumberFormat;
import java.util.Locale;

public class SummaryActivity extends AppCompatActivity {

    private TextView tekstRozmiar;
    private TextView tekstCiasto;
    private TextView tekstLiczbaSztuk;
    private TextView tekstSuma;
    private Button przyciskPowrot;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        tekstRozmiar = findViewById(R.id.tekstRozmiar);
        tekstCiasto = findViewById(R.id.tekstCiasto);
        tekstLiczbaSztuk = findViewById(R.id.tekstLiczbaSztuk);
        tekstSuma = findViewById(R.id.tekstSuma);
        przyciskPowrot = findViewById(R.id.przyciskPowrot);

        String rozmiar = getIntent().getStringExtra("rozmiar");
        int cena = getIntent().getIntExtra("cena", 35);
        boolean grubeCiasto = getIntent().getBooleanExtra("grubeCiasto", false);
        int liczbaSztuk = getIntent().getIntExtra("liczbaSztuk", 1);

        if (rozmiar == null) {
            rozmiar = "Średnia";
        }

        tekstRozmiar.setText("Rozmiar: " + rozmiar);
        tekstCiasto.setText("Ciasto: " + (grubeCiasto ? "Grube" : "Cienkie"));
        tekstLiczbaSztuk.setText("Liczba sztuk: " + liczbaSztuk);

        int doplataZaCiasto = grubeCiasto ? 5 : 0;
        double suma = (cena + doplataZaCiasto) * liczbaSztuk;

        NumberFormat formatCeny =
                NumberFormat.getNumberInstance(Locale.forLanguageTag("pl-PL"));

        formatCeny.setMinimumFractionDigits(2);
        formatCeny.setMaximumFractionDigits(2);

        String sformatowanaSuma = formatCeny.format(suma);
        tekstSuma.setText("Razem: " + sformatowanaSuma + " PLN");

        przyciskPowrot.setOnClickListener(v -> finish());
    }
}