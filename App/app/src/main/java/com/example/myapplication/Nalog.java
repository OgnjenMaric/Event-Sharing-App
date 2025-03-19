package com.example.myapplication;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Base64;

public class Nalog implements Serializable {
    String ime;
    String email;
    String lozinka;
    String id;
    ArrayList<Dogadjaj> likes;
    String slika;

    Nalog(String ime, String email, String lozinka, String id, ArrayList<Dogadjaj> likes,String slika){
        this.ime = ime;
        this.email = email;
        this.lozinka = lozinka;
        this.id = id;
        this.likes = likes;
        this.slika = slika;

    }

    public String getIme(){
        return this.ime;
    }

    public void setIme(String ime){
        this.ime = ime;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getLozinka() {
        return this.lozinka;
    }

    public void setLozinka(String lozinka) {
        this.lozinka = lozinka;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public ArrayList<Dogadjaj> getLikes() {
        return likes;
    }

    public void setLikes(ArrayList<Dogadjaj> likes) {
        this.likes = likes;
    }

    public String getSlika() {
        return slika;
    }

    public void setSlika(String slika) {
        this.slika = slika;
    }

}

