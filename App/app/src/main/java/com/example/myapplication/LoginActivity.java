package com.example.myapplication;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class LoginActivity extends AppCompatActivity {
    ArrayList<Nalog> nalozi;
    ArrayList<Dogadjaj> svidjaMiSe;
    Nalog nalog;
    ImageView slika;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        nalozi = new ArrayList<>();
        ApiHandler apiHandler = new ApiHandler();
        apiHandler.getUsers(nalozi,this);
        slika = findViewById(R.id.slika1);
        slika.setImageResource(R.drawable.meetapp1);

        setupLogin();
        setupRegister();

    }


    private void setupLogin(){
        Button login = findViewById(R.id.loginDugme1);
        EditText ime = findViewById(R.id.rkorisnickoIme);
        EditText lozinka = findViewById(R.id.rlozinka);
        TextView imeMsg = findViewById(R.id.rkImeMsg);
        TextView lozinkaMsg = findViewById(R.id.rlozinkaMsg);
        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                check();
            }
        });

    }

    private void setupRegister(){
        Button register;
        register = findViewById(R.id.registerDugme);
        register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
                startActivity(intent);
            }
        });

    }
    private void check(){
        EditText ime = findViewById(R.id.rkorisnickoIme);
        EditText lozinka = findViewById(R.id.rlozinka);
        TextView imeMsg = findViewById(R.id.rkImeMsg);
        TextView lozinkaMsg = findViewById(R.id.rlozinkaMsg);
        boolean t = false;
        if(ime.getText().toString().isEmpty()){
            imeMsg.setText("obavezno polje!");
        } else if (lozinka.getText().toString().isEmpty()) {
            lozinkaMsg.setText("obavezno polje!");
        }else{
            imeMsg.setText("");
            lozinkaMsg.setText("");
            if(!nalozi.isEmpty()) {
                for (Nalog n : nalozi) {
                    if (n.getIme().equals(ime.getText().toString()) && n.getLozinka().equals(lozinka.getText().toString())) {
                        t = true;
                        Intent i = new Intent(LoginActivity.this, MenuActivity.class);
                        i.putExtra("nalozi",nalozi);
                        i.putExtra("indeksNalog", nalozi.indexOf(n));
                        nalog = n;
                        i.putExtra("nalog", nalog);
                        startActivity(i);
                        finish();
                    }
                }
                if (!t) {
                    imeMsg.setText("nalog za unetim parametrima ne postoji!");
                }
            }
        }

    }

}
