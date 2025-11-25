package com.example.tableview33;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// Person...
public class Person implements Serializable {
    private int id;
    private String navn;
    private List<Adresse> adresser = new ArrayList<>();
    private static final long serialVersionUID = 2L;

    public Person(int id1, String navn1) {
        id = id1;
        navn = navn1;
    }

    public String getId() {
        return String.valueOf(id);
    }

    public String getNavn() {
        return navn;
    }

    public void setNavn(String n) {
        navn = n;
    }

    public void setId(String id1) {
        this.id = Integer.parseInt(id1);
    }

    // ADRESSER NYT
    public void addAdresse(Adresse a) {
        adresser.add(a);
    }

    // ADRESSER NYT
    public List<Adresse> getAdresser() {
        return adresser;
    }

    @Override
    public String toString() {
        return id + " " + navn;
    }
}
