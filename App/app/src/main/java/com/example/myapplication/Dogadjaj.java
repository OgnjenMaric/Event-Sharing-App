package com.example.myapplication;

import java.io.Serializable;
import java.net.URL;
import java.util.Objects;

public class Dogadjaj implements Serializable {
    String id;
    String organizator;
    String datum;
    String vreme;
    String opis;
    String adresa;
    String kategorija;

    Dogadjaj(String id,String organizator, String datum, String vreme, String opis, String adresa,String kategorija){
        this.id = id;
        this.organizator = organizator;
        this.datum = datum;
        this.vreme = vreme;
        this.opis = opis;
        this.adresa = adresa;
        this.kategorija = kategorija;

    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getOrganizator(){
        return this.organizator;
    }

    public void setOrganizator(String organizator){
        this.organizator = organizator;
    }

    public String getDatum() {
        return this.datum;
    }

    public void setDatum(String datum) {
        this.datum = datum;
    }

    public String getVreme() {
        return vreme;
    }

    public void setVreme(String vreme) {
        this.vreme = vreme;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    public String getAdresa() {
        return adresa;
    }

    public void setAdresa(String adresa) {
        this.adresa = adresa;
    }

    public String getKategorija() {
        return kategorija;
    }

    public void setKategorija(String kategorija) {
        this.kategorija = kategorija;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Dogadjaj dogadjaj = (Dogadjaj) o;
        return Objects.equals(id, dogadjaj.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }


}
