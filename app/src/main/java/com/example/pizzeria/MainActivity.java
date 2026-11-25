package com.example.pizzeria;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private RadioGroup grupaRozmiaru;
    private Spinner listaRozmiaru;
    private CheckBox poleGrubeCiasto;
    private EditText poleLiczbySztuk;
    private Button przyciskPodsumowania;

    private final String[] rozmiary = {
            "Mała 25 zł",
            "Średnia 35 zł",
            "Duża 45 zł"
    };

    private int wybranyRozmiar = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        grupaRozmiaru = findViewById(R.id.grupaRozmiaru);
        listaRozmiaru = findViewById(R.id.listaRozmiaru);
        poleGrubeCiasto = findViewById(R.id.poleGrubeCiasto);
        poleLiczbySztuk = findViewById(R.id.poleLiczbySztuk);
        przyciskPodsumowania = findViewById(R.id.przyciskPodsumowania);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                rozmiary
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        listaRozmiaru.setAdapter(adapter);

        if (savedInstanceState != null) {
            wybranyRozmiar = savedInstanceState.getInt(
                    "wybranyRozmiar", 1
            );

            poleGrubeCiasto.setChecked(
                    savedInstanceState.getBoolean("grubeCiasto", false)
            );

            poleLiczbySztuk.setText(
                    savedInstanceState.getString("liczbaSztuk", "1")
            );
        }

        ustawWyborRozmiaru();

        przyciskPodsumowania.setOnClickListener(
                v -> otworzPodsumowanie()
        );
    }

    private void ustawWyborRozmiaru() {
        int orientacja = getResources()
                .getConfiguration().orientation;

        if (orientacja == Configuration.ORIENTATION_LANDSCAPE) {

            // Ekran poziomy: lista rozwijana
            grupaRozmiaru.setVisibility(View.GONE);
            listaRozmiaru.setVisibility(View.VISIBLE);

            listaRozmiaru.setSelection(wybranyRozmiar);

            listaRozmiaru.setOnItemSelectedListener(
                    new AdapterView.OnItemSelectedListener() {
                        @Override
                        public void onItemSelected(
                                AdapterView<?> rodzic,
                                View widok,
                                int pozycja,
                                long id) {

                            wybranyRozmiar = pozycja;
                        }

                        @Override
                        public void onNothingSelected(
                                AdapterView<?> rodzic) {
                        }
                    }
            );

        } else {

            // Ekran pionowy: przyciski RadioButton
            listaRozmiaru.setVisibility(View.GONE);
            grupaRozmiaru.setVisibility(View.VISIBLE);

            int[] identyfikatory = {
                    R.id.radioMala,
                    R.id.radioSrednia,
                    R.id.radioDuza
            };

            grupaRozmiaru.setOnCheckedChangeListener(null);
            grupaRozmiaru.check(identyfikatory[wybranyRozmiar]);

            grupaRozmiaru.setOnCheckedChangeListener(
                    (grupa, zaznaczonyId) -> {
                        if (zaznaczonyId == R.id.radioMala) {
                            wybranyRozmiar = 0;
                        } else if (zaznaczonyId == R.id.radioSrednia) {
                            wybranyRozmiar = 1;
                        } else if (zaznaczonyId == R.id.radioDuza) {
                            wybranyRozmiar = 2;
                        }
                    }
            );
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle stan) {
        super.onSaveInstanceState(stan);

        stan.putInt("wybranyRozmiar", wybranyRozmiar);

        stan.putBoolean(
                "grubeCiasto",
                poleGrubeCiasto.isChecked()
        );

        stan.putString(
                "liczbaSztuk",
                poleLiczbySztuk.getText().toString()
        );
    }

    private void otworzPodsumowanie() {
        String tekstLiczbySztuk = poleLiczbySztuk
                .getText().toString().trim();

        if (tekstLiczbySztuk.isEmpty()) {
            poleLiczbySztuk.setError("Podaj liczbę sztuk");
            poleLiczbySztuk.requestFocus();
            return;
        }

        int liczbaSztuk;

        try {
            liczbaSztuk = Integer.parseInt(tekstLiczbySztuk);
        } catch (NumberFormatException e) {
            poleLiczbySztuk.setError("Podaj poprawną liczbę");
            poleLiczbySztuk.requestFocus();
            return;
        }

        if (liczbaSztuk < 1 || liczbaSztuk > 9999) {
            poleLiczbySztuk.setError(
                    "Liczba sztuk musi wynosić od 1 do 9999"
            );
            poleLiczbySztuk.requestFocus();
            return;
        }

        String rozmiar;
        int cena;

        switch (wybranyRozmiar) {
            case 0:
                rozmiar = "Mała";
                cena = 25;
                break;

            case 2:
                rozmiar = "Duża";
                cena = 45;
                break;

            default:
                rozmiar = "Średnia";
                cena = 35;
                break;
        }

        boolean grubeCiasto = poleGrubeCiasto.isChecked();

        Intent zamiar = new Intent(
                MainActivity.this,
                SummaryActivity.class
        );

        zamiar.putExtra("rozmiar", rozmiar);
        zamiar.putExtra("cena", cena);
        zamiar.putExtra("grubeCiasto", grubeCiasto);
        zamiar.putExtra("liczbaSztuk", liczbaSztuk);

        startActivity(zamiar);
    }
}
