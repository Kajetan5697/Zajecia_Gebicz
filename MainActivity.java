package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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
    public void walidacja(View view) {

        EditText imie = findViewById(R.id.imie);
        String imieS = imie.toString().trim();
        EditText nazwisko = findViewById(R.id.nazwisko);
        String nazwiskoS = nazwisko.toString().trim();
        EditText email = findViewById(R.id.email);
        String emailS = email.toString().trim();
        EditText haslo = findViewById(R.id.haslo);
        String hasloS = haslo.toString().trim();

        boolean malpa = false;
        boolean kropka = false;
        boolean duza = false;
        boolean mala = false;
        boolean special = false;

        if(imieS.isEmpty() || nazwiskoS.isEmpty() || emailS.isEmpty() || hasloS.isEmpty()) {
            Toast.makeText(this, "Uzupełnij wszystkie pola", Toast.LENGTH_SHORT).show();
        }else if(malpa != emailS.contains("@") || kropka != emailS.contains(".")) {
            Toast.makeText(this, "Podaj poprawny email", Toast.LENGTH_SHORT).show();
        }else if(hasloS.length() < 8 || duza != hasloS.matches(".*[A-Z].*") || mala != hasloS.matches(".*[a-z]*.") || special != hasloS.matches(".*[^a-zA-Z0-9].*")) {
            Toast.makeText(this, "Hasło musi zawierać co najmniej 8 znaków, Dużą/Małą literę, znak specjalny (aktualizujące się które wymaganie nie jest spełniane)", Toast.LENGTH_SHORT).show();
        }else {
            Toast.makeText(this, "Wszystkie dane są poprawne", Toast.LENGTH_SHORT).show();
        }

    }

}
