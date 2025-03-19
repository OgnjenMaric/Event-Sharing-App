package com.example.myapplication;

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

import java.util.ArrayList;

public class AddDogadjajActivity extends AppCompatActivity {
    EditText datum,vreme,opis,adresa,kategorija;
    TextView adresaMsg;
    Button add;
    Nalog nalog;
    ApiHandler apiHandler;
    ArrayList<Dogadjaj> dogadjaji;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_dogadjaj);

        Intent intent = getIntent();
        nalog = (Nalog) intent.getSerializableExtra("nalog");
        dogadjaji = (ArrayList<Dogadjaj>) intent.getSerializableExtra("dogadjaji");

        datum = findViewById(R.id.dDatum);
        vreme = findViewById(R.id.dVreme);
        opis = findViewById(R.id.dOpis);
        adresa = findViewById(R.id.dAdresa);
        add = findViewById(R.id.buttonNekoDugme);
        adresaMsg = findViewById(R.id.dAdresaMsg);
        kategorija = findViewById(R.id.dKategorija);
        apiHandler = new ApiHandler();
        setupAdd();

    }


    private void checkDatum(){
        if(!datum.getText().toString().isEmpty()){
            checkVreme();
        }
    }
    private void checkVreme(){
        if(!vreme.getText().toString().isEmpty()){
            checkOpis();
        }
    }
    private void checkOpis(){
        if(!opis.getText().toString().isEmpty()){
            checkAdresa();
        }
    }
    private void checkAdresa(){
        if(!adresa.getText().toString().isEmpty()){
            if(adresa.getText().toString().contains("https://maps.app.goo.gl")){
                addDogadjaj();
            }else adresaMsg.setText("link je neispravan ili nije od google mapa!");
        }else adresaMsg.setText("ovo polje je obavezno!");
    }
    private void addDogadjaj(){
        apiHandler.addDogadjaj(nalog.getIme(),
                datum.getText().toString(),
                vreme.getText().toString(),
                opis.getText().toString(),
                adresa.getText().toString(),
                kategorija.getText().toString(),
                this);
        Intent intent = new Intent(AddDogadjajActivity.this, AccountActivity.class);
        intent.putExtra("dogadjaji",dogadjaji);
        intent.putExtra("nalog", nalog);
        startActivity(intent);
        finish();
    }

    private void setupAdd(){
        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
            checkDatum();
            }
        });
    }
}