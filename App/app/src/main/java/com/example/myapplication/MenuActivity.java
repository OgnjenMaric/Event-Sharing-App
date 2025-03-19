package com.example.myapplication;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.net.URL;
import java.util.ArrayList;

public class MenuActivity extends AppCompatActivity {
    Context c;
    ArrayList<Dogadjaj> dogadjaji;
    ArrayList<Dogadjaj> showndogadjaji;
    LinearLayout mainLayout;
    ConstraintLayout subLayout;
    EditText search;
    ArrayList<LinearLayout> children;
    Nalog nalog;
    Intent i;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_menu);
        children = new ArrayList<>();
        i = getIntent();

        nalog = (Nalog) i.getSerializableExtra("nalog");
        dogadjaji = new ArrayList<>();

        ApiHandler apiHandler = new ApiHandler();
        apiHandler.getDogadjaji(dogadjaji,this);
        Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                setupData();
                generateData();
                setupSearch();
                setupAccountButton();
            }
        }, 1000);

    }

    private void setupData(){
        showndogadjaji = dogadjaji;
    }

    private void generateData(){
        LayoutInflater inflater = LayoutInflater.from(this);
        mainLayout = findViewById(R.id.scrollDogadjaji);

        TextView organizator,datum,vreme,opis,adresa,kategorija;
        ImageView slika;
        ConstraintLayout dogadjaj;

        for(final Dogadjaj k : showndogadjaji){

            subLayout = (ConstraintLayout) inflater.inflate(R.layout.skup, mainLayout,false);

            organizator = subLayout.findViewById(R.id.organizator);
            datum = subLayout.findViewById(R.id.datum);
            vreme = subLayout.findViewById(R.id.vreme);
            opis = subLayout.findViewById(R.id.opis);
            adresa = subLayout.findViewById(R.id.adresa);
            slika = subLayout.findViewById(R.id.slika);
            kategorija = subLayout.findViewById(R.id.kategorija);
            dogadjaj = subLayout.findViewById(R.id.dogadjaj);

            dogadjaj.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent i = new Intent(MenuActivity.this, DogadjajActivity.class);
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
            kategorija.setText(k.getKategorija());
            slika.setImageResource(R.drawable.ic_launcher_background);

            mainLayout.addView(subLayout);


        }
    }

    private void setupSearch(){
       search = findViewById(R.id.pretragaDogadjaja);
       search.addTextChangedListener(new TextWatcher() {
           @Override
           public void beforeTextChanged(CharSequence s, int start, int count, int after) {

           }

           @Override
           public void onTextChanged(CharSequence s, int start, int before, int count) {

               showndogadjaji = new ArrayList<Dogadjaj>();
               if(search.getText().toString().isEmpty()){
                   showndogadjaji = dogadjaji;
               }
               else{
                   showndogadjaji.clear();
                   for(Dogadjaj k : dogadjaji){
                       if(k.getOrganizator().contains(search.getText().toString())||
                       k.getDatum().contains(search.getText().toString()) ||
                       k.getVreme().contains(search.getText().toString()) ||
                       k.getKategorija().contains(search.getText().toString())){
                           showndogadjaji.add(k);
                       }
                   }


               }
               mainLayout.removeAllViews();
               generateData();
               



           }

           @Override
           public void afterTextChanged(Editable s) {

           }
       });

    }

    private void setupAccountButton(){
        Button accDugme = findViewById(R.id.dugmeNalog);
        accDugme.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MenuActivity.this , AccountActivity.class);
                i.putExtra("dogadjaji", dogadjaji);
                i.putExtra("nalog",nalog);
                startActivity(i);
            }
        });


    }

}