package com.example.tableview33;

import java.io.Serializable;

// ADRESSER NYT...
public class Adresse implements Serializable {
    private String vej;
    private String nr;
    private static final long serialVersionUID = 1L;

    public Adresse(String v, String n) {
        vej = v;
        nr = n;
    }

    public String getVej() { return vej; }

    public String getNr() { return nr; }

    public void setVej(String v) { vej = v; }

    public void setNr(String n) { nr = n; }

    @Override
    public String toString() {
        return vej+" "+nr;
    }
}
