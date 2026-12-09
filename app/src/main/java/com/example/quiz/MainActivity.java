package com.example.quiz;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    int ilosc_punktow = 0;
    String[] pytania = {"Które to schornisko?", "Zwierze na zdjęciu to", "W oddali są widoczne"};

    String[] odpowiedziA = {"Na Rysiance", "owczarek", "Himalaje"};
    String[] odpowiedziB = {"Na Wielkiej Raczy", "wilk", "Alpy"};
    String[] odpowiedziC = {"Na Wielkiej Rycerzowej", "kozica", "Tatry"};

    int aktualnePytane = 0;

    int[] idObrazow = {
            R.drawable.zad1,
            R.drawable.zad2,
            R.drawable.zad3
    };

    int[] poprawne = {2, 1, 3};

    Button przycisk;
    RadioGroup radiogrupa;
    RadioButton odpA, odpB, odpC;
    ImageView obraz;
    TextView pytanie, punkty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        przycisk = findViewById(R.id.przycisk);
        radiogrupa = findViewById(R.id.radiogrupa);
        odpA = findViewById(R.id.odpA);
        odpB = findViewById(R.id.odpB);
        odpC = findViewById(R.id.odpC);
        obraz = findViewById(R.id.obraz);
        pytanie = findViewById(R.id.pytanie);
        punkty = findViewById(R.id.punkty);

        przycisk.setOnClickListener(v -> {
            int idZazanczony = radiogrupa.getCheckedRadioButtonId();
            int wybrany = 0;

            if ( idZazanczony == odpA.getId() )
                wybrany = 1;
            else if ( idZazanczony == odpB.getId() )
                wybrany = 2;
            else if ( idZazanczony == odpC.getId() )
                wybrany = 3;

            if (wybrany == poprawne[aktualnePytane])
                ilosc_punktow++;

            punkty.setText("Punkty: " + ilosc_punktow);

            aktualnePytane++;

            if ( aktualnePytane >= pytania.length )
                aktualnePytane = 0;
            wyswietlPytanie();
        });
    }

    private void wyswietlPytanie(){
        pytanie.setText(pytania[aktualnePytane]);
        odpA.setText(odpowiedziA[aktualnePytane]);
        odpB.setText(odpowiedziB[aktualnePytane]);
        odpC.setText(odpowiedziC[aktualnePytane]);
        obraz.setImageResource(idObrazow[aktualnePytane]);
        radiogrupa.clearCheck();
    }
}