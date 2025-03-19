package com.example.myapplication;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.Layout;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class AccountActivity extends AppCompatActivity {
    private static final int PICK_IMAGE = 1;
    private static final int TAKE_PHOTO = 2;
    Intent i;
    LinearLayout mainLayout,mainLayoutLikes;
    ConstraintLayout subLayout;
    ArrayList<Dogadjaj> dogadjaji;
    ArrayList<Dogadjaj> filteredDogadjaji;
    ImageView slika;
    Nalog nalog;
    int indeks;
    Button add;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_account);
        i = getIntent();

        nalog = (Nalog) i.getSerializableExtra("nalog");
        dogadjaji = (ArrayList<Dogadjaj>) i.getSerializableExtra("dogadjaji");

        indeks = i.getIntExtra("indeks",0);

        filteredDogadjaji = new ArrayList<Dogadjaj>();

        findViewById(R.id.accountMoji).setBackgroundColor(Color.parseColor("#3246A0"));

        add = findViewById(R.id.settingsButton);
        TextView ime = findViewById(R.id.accountIme);
        ime.setText(nalog.getIme());
        slika = findViewById(R.id.accountSlika);
        slika.setImageResource(R.drawable.ic_launcher_background);

        slika.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openImagePicker();
            }
        });

        setupMenuButton();
        setupMojiDogadjaji();
        setupMojiDugme();
        setupLikesDugme();
        generateDataMoji();
        setupAdd();
    }
    private void setupMenuButton(){
        Button menuButton = findViewById(R.id.accountMeni);
        menuButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(AccountActivity.this, MenuActivity.class);
                i.putExtra("nalog",nalog);
                startActivity(i);

            }
        });

    }

    private void generateData(){
        LayoutInflater inflater = LayoutInflater.from(this);
        mainLayoutLikes = findViewById(R.id.scrollDogadjaji);

        TextView organizator,datum,vreme,opis,adresa,kategorija;
        ImageView slika;
        ConstraintLayout dogadjaj;
        Button delete;

        for(Dogadjaj k : filteredDogadjaji){

            subLayout = (ConstraintLayout) inflater.inflate(R.layout.skup_like, mainLayoutLikes,false);

            organizator = subLayout.findViewById(R.id.organizator);
            datum = subLayout.findViewById(R.id.datum);
            vreme = subLayout.findViewById(R.id.vreme);
            opis = subLayout.findViewById(R.id.opis);
            adresa = subLayout.findViewById(R.id.adresa);
            slika = subLayout.findViewById(R.id.slika);
            kategorija = subLayout.findViewById(R.id.skategorija);
            dogadjaj = subLayout.findViewById(R.id.dogadjaj);
            delete = subLayout.findViewById(R.id.delete);

            delete.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ApiHandler apiHandler = new ApiHandler();
                    nalog.getLikes().remove(k);
                    apiHandler.updateItem(nalog.getId(),nalog.getIme(),nalog.getEmail(), nalog.getLozinka(), nalog.getLikes(), AccountActivity.this);
                    mainLayoutLikes.removeAllViews();
                    filteredDogadjaji.clear();
                    setupLikes();
                    generateData();
                }
            });

            dogadjaj.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent i = new Intent(AccountActivity.this, DogadjajActivity.class);
                    i.putExtra("dogadjaji",dogadjaji);
                    i.putExtra("indeks", dogadjaji.indexOf(k));
                    startActivity(i);
                    finish();
                }
            });

            organizator.setText(k.getOrganizator());
            datum.setText(k.getDatum());
            vreme.setText(k.getVreme());
            opis.setText(k.getOpis());
            adresa.setText(k.getAdresa());
            slika.setImageResource(R.drawable.ic_launcher_background);
            kategorija.setText(k.getKategorija());

            mainLayoutLikes.addView(subLayout);


        }
    }

    private void generateDataMoji(){
        LayoutInflater inflater = LayoutInflater.from(this);
        mainLayout = findViewById(R.id.scrollDogadjaji);

        TextView organizator,datum,vreme,opis,adresa,kategorija;
        ImageView slika;
        ConstraintLayout dogadjaj;
        Button delete;

        for(Dogadjaj k : filteredDogadjaji){

            subLayout = (ConstraintLayout) inflater.inflate(R.layout.skup_moj, mainLayout,false);

            organizator = subLayout.findViewById(R.id.organizator);
            datum = subLayout.findViewById(R.id.datum);
            vreme = subLayout.findViewById(R.id.vreme);
            opis = subLayout.findViewById(R.id.opis);
            adresa = subLayout.findViewById(R.id.adresa);
            slika = subLayout.findViewById(R.id.slika);
            kategorija = subLayout.findViewById(R.id.skategorija2);
            dogadjaj = subLayout.findViewById(R.id.dogadjaj);
            delete = subLayout.findViewById(R.id.delete);

            delete.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    ApiHandler apiHandler = new ApiHandler();
                    apiHandler.deleteDogadjaj(k.getId(), AccountActivity.this);
                    dogadjaji.remove(k);
                    mainLayout.removeAllViews();
                    filteredDogadjaji.clear();
                    setupMojiDogadjaji();
                    generateDataMoji();
                }
            });

            dogadjaj.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent i = new Intent(AccountActivity.this, DogadjajActivity.class);
                    i.putExtra("dogadjaji",dogadjaji);
                    i.putExtra("indeks", dogadjaji.indexOf(k));
                    i.putExtra("nalog",nalog);
                    startActivity(i);
                    finish();
                }
            });

            organizator.setText(k.getOrganizator());
            datum.setText(k.getDatum());
            vreme.setText(k.getVreme());
            opis.setText(k.getOpis());
            adresa.setText(k.getAdresa());
            slika.setImageResource(R.drawable.ic_launcher_background);
            kategorija.setText(k.getKategorija());

            mainLayout.addView(subLayout);


        }
    }
    private void setupMojiDogadjaji(){
        TextView msg = findViewById(R.id.msg);
        msg.setText("");
        for(Dogadjaj k : dogadjaji){
            if(k.getOrganizator().equals(nalog.getIme())){
                filteredDogadjaji.add(k);
            }
        }
        if(filteredDogadjaji.isEmpty()){
            msg.setText("Nemate ni jedan dogadjaj!");
        }

    }
    private void setupMojiDugme(){
        Button mojiDogadjaji = findViewById(R.id.accountMoji);
        Button mojiLikes = findViewById(R.id.accountLike);
        mainLayout = findViewById(R.id.scrollDogadjaji);
        mojiDogadjaji.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mojiDogadjaji.setBackgroundColor(Color.parseColor("#3246A0"));
                mojiLikes.setBackgroundColor(Color.parseColor("#3F51B5"));
                mainLayout.removeAllViews();
                filteredDogadjaji.clear();
                setupMojiDogadjaji();
                generateDataMoji();
            }
        });
    }
    private void setupLikes(){
        TextView msg = findViewById(R.id.msg);
        msg.setText("");
        if(nalog.getLikes().isEmpty()){
            msg.setText("Niste ništa lajkovali!");
        }
        else {
            filteredDogadjaji.addAll(nalog.getLikes());
        }

    }

    private void setupLikesDugme(){
        Button likeDugme = findViewById(R.id.accountLike);
        Button mojiDogadjaji = findViewById(R.id.accountMoji);
        mainLayout = findViewById(R.id.scrollDogadjaji);
        likeDugme.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                likeDugme.setBackgroundColor(Color.parseColor("#3246A0"));
                mojiDogadjaji.setBackgroundColor(Color.parseColor("#3F51B5"));
                mainLayout.removeAllViews();
                filteredDogadjaji.clear();
                setupLikes();
                generateData();
            }
        });
    }
    private void setupAdd(){
        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AccountActivity.this, AddDogadjajActivity.class);
                intent.putExtra("nalog",nalog);
                intent.putExtra("dogadjaji",dogadjaji);
                startActivity(intent);
            }
        });
    }

    private void openImagePicker() {
        String[] options = {"Choose from Gallery", "Take a Photo"};
        new androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle("Select Image")
                .setItems(options, (dialog, which) -> {
                    if (which == 0) {

                        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                        startActivityForResult(intent, PICK_IMAGE);
                    } else {

                        Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                        startActivityForResult(intent, TAKE_PHOTO);
                    }
                })
                .show();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode == RESULT_OK) {
            if (requestCode == PICK_IMAGE && data != null) {
                Uri selectedImage = data.getData();
                slika.setImageURI(selectedImage);
            } else if (requestCode == TAKE_PHOTO && data != null) {
                Bitmap photo = (Bitmap) data.getExtras().get("data");
                slika.setImageBitmap(photo);
            }
        } else {
            Toast.makeText(this, "Image selection canceled", Toast.LENGTH_SHORT).show();
        }
    }
}