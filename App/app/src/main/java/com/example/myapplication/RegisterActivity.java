package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class RegisterActivity extends AppCompatActivity {
    ArrayList<Nalog> nalozi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);
        nalozi = new ArrayList<>();
        ApiHandler apiHandler = new ApiHandler();
        apiHandler.getUsers(nalozi,this);
        setupRegisterButton();
        setupLoginButton();
    }
    public void setupRegisterButton(){
        Button register = findViewById(R.id.registerDugme1);
        register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkIme();
            }
        });
    }

    public void checkIme(){
        EditText ime;
        TextView msgIme;
        ime = findViewById(R.id.rkorisnickoIme);
        msgIme = findViewById(R.id.rkImeMsg);
        if(ime.getText().toString().isEmpty()){
            msgIme.setText("ovo polje je obavezno!");
        } else{
            if (ime.getText().toString().contains(" ")){
                msgIme.setText("razmaci nisu dozvoljeni!");
            }else checkImeDuplicate();
        }
    }
    public void checkImeDuplicate(){
        EditText ime;
        TextView msgIme;
        ime = findViewById(R.id.rkorisnickoIme);
        msgIme = findViewById(R.id.rkImeMsg);

        boolean isDuplicate = false;

        for (Nalog n : nalozi) {
            if (n.getIme().equals(ime.getText().toString())) {
                isDuplicate = true;
                break;
            }
        }

        if (isDuplicate) {
            msgIme.setText("Ime je vec u upotrebi!");
        } else checkLozinka();

    }

    public void checkLozinka(){
        EditText lozinka,lozinka2;
        TextView lozinkaMsg,lozinka2Msg;
        lozinka = findViewById(R.id.rlozinka);
        lozinka2 = findViewById(R.id.rLozinka2);
        lozinkaMsg = findViewById(R.id.rlozinkaMsg);
        lozinka2Msg = findViewById(R.id.rlozinkaMsg2);
        if(lozinka.getText().toString().isEmpty()){
            lozinkaMsg.setText("ovo polje je obavezno!");
        } else if (lozinka2.getText().toString().isEmpty()) {
            lozinka2Msg.setText("ovo polje je obavezno!");
        } else if (!lozinka.getText().toString().equals(lozinka2.getText().toString())) {
            lozinkaMsg.setText("lozinke se ne podudaraju!");
        }else checkEmail();

    }
    public void checkEmail(){
        EditText email,lozinka,ime;
        TextView emailMsg;
        Button register;
        ime = findViewById(R.id.rkorisnickoIme);
        lozinka = findViewById(R.id.rlozinka);
        register = findViewById(R.id.registerDugme1);
        email = findViewById(R.id.email);
        emailMsg = findViewById(R.id.emailMsg);
        if(!email.getText().toString().contains("@gmail.com")){
            emailMsg.setText("email nije validan");
        }else if(email.getText().toString().contains(" ")) {
            emailMsg.setText("email nije validan");
        } else {
            ApiHandler apiHandler = new ApiHandler();
            apiHandler.registerUser(ime.getText().toString(),email.getText().toString(),lozinka.getText().toString(),this);
            Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
            startActivity(intent);


        }
    }
    public void setupLoginButton(){
        Button login;
        login = findViewById(R.id.loginDugme1);
        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(RegisterActivity.this, LoginActivity.class);
                startActivity(i);
            }
        });
    }

}