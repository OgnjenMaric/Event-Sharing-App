package com.example.myapplication;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class DogadjajActivity extends AppCompatActivity {

    ArrayList<Dogadjaj> dogadjaji;
    Button like,lokacija;
    TextView organizator,opis,datum,vreme;
    ImageView slika;
    ApiHandler apiHandler;
    int indeks;
    Nalog nalog;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dogadjaj);
        Intent intent = getIntent();

        apiHandler = new ApiHandler();
        dogadjaji = new ArrayList<>();
        dogadjaji = (ArrayList<Dogadjaj>) intent.getSerializableExtra("dogadjaji");
        indeks = intent.getIntExtra("indeks",1);
        nalog = (Nalog) intent.getSerializableExtra("nalog");

        setupDogadjaj();
        setupLokacija();
        setupLike();
        setupMenu();
        setupAcc();
    }

    public void setupLokacija(){
        lokacija = findViewById(R.id.lokacijaButton);
        String url = dogadjaji.get(indeks).getAdresa();
        lokacija.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));


                if (intent.resolveActivity(getPackageManager()) != null) {
                    startActivity(intent);
                } else {
                    Toast.makeText(DogadjajActivity.this, "No browser found!", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    public void setupDogadjaj(){
        organizator = findViewById(R.id.dogadjajOrganizator);
        opis = findViewById(R.id.opis);
        datum = findViewById(R.id.dogadjajDatum);
        vreme = findViewById(R.id.dogadjajVreme);
        slika = findViewById(R.id.dogadjajSlika);

        organizator.setText(dogadjaji.get(indeks).getOrganizator());
        opis.setText(dogadjaji.get(indeks).getOpis());
        datum.setText(dogadjaji.get(indeks).getDatum());
        vreme.setText(dogadjaji.get(indeks).getVreme());
        slika.setImageResource(R.drawable.ic_launcher_background);

    }
    private void setupLike() {
        like = findViewById(R.id.buttonLike);
        Dogadjaj dogadjaj = dogadjaji.get(indeks);
        ArrayList<Dogadjaj> mojiLikes = nalog.getLikes();
        if(mojiLikes.contains(dogadjaj)){
            like.setBackgroundResource(R.drawable.heart_full);
        }
        like.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (!mojiLikes.contains(dogadjaj)) {
                    mojiLikes.add(dogadjaj);
                    like.setBackgroundResource(R.drawable.heart_full);
                } else {
                    mojiLikes.remove(dogadjaj);
                    like.setBackgroundResource(R.drawable.heart_24);
                }


                apiHandler.updateItem(
                        nalog.getId(),
                        nalog.getIme(),
                        nalog.getEmail(),
                        nalog.getLozinka(),
                        mojiLikes,
                        DogadjajActivity.this
                );
            }
        });
    }
    private void setupMenu(){
        Button menu = findViewById(R.id.dugmeMeni2);
        menu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DogadjajActivity.this, MenuActivity.class);
                intent.putExtra("nalog",nalog);
                startActivity(intent);
            }
        });
    }

    private void setupAcc(){
        Button accDugme = findViewById(R.id.dugmeNalog2);
        accDugme.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DogadjajActivity.this , AccountActivity.class);
                intent.putExtra("dogadjaji", dogadjaji);
                intent.putExtra("nalog",nalog);
                startActivity(intent);
            }
        });
    }
}