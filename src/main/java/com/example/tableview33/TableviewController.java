package com.example.tableview33;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;

import java.io.*;
import java.util.ArrayList;
import java.util.Optional;

// Controller...
public class TableviewController {
    // ADRESSER NYT
    @FXML
    private ListView<Adresse> adresseliste = new ListView<Adresse>();
    private ObservableList<Adresse> adresser = FXCollections.observableArrayList();

    @FXML
    private TableColumn<Person, String> kolonneID;

    @FXML
    private TableColumn<Person, String> kolonneNavn;

    @FXML
    private TableView<Person> persontabel;

    private ObservableList<Person> persondata = FXCollections.observableArrayList();

    public void initialize() throws IOException, ClassNotFoundException {
        kolonneID.setCellValueFactory(new PropertyValueFactory<Person, String>("id"));
        kolonneNavn.setCellValueFactory(new PropertyValueFactory<Person, String>("navn"));

/*
        // Testdata
        tabeldata.add(new Person(1, "Jacob"));
        tabeldata.add(new Person(3,"Isabella"));
        tabeldata.add(new Person(6,"Isabella2"));
        tabeldata.add(new Person(3,"Nana"));
        tabeldata.add(new Person(5,"Grete"));
        tabeldata.add(new Person(13, "Jacob P."));
        tabeldata.add(new Person(31,"Isabella"));
        tabeldata.add(new Person(62,"Isabella2"));
        tabeldata.add(new Person(13,"Nana Q."));
        tabeldata.add(new Person(5,"Grete"));

        // ADRESSER NYT
        Person p = new Person(11,"Kasper");
        p.addAdresse(new Adresse("Gladvej", "15B"));
        p.addAdresse(new Adresse("Tristvej", "17"));
        tabeldata.add(p);
*/

        // Vi starter med at indlæse objekter fra tidligere. Hvis filen ikke finde fanger vi fejlen.
        try {
            persondata = læsObjekter();
        } catch (FileNotFoundException ex) {};

        // Knyt tabeldata og GUI elementer sammen
        persontabel.setItems(persondata);
        adresseliste.setItems(adresser);

    }

    @FXML
    void sletPerson(ActionEvent event) {
        // Slet valgt person (inkl. tilhørende adresser) og sørg for at adressevinduet også bliver tomt
        Person p = persontabel.getSelectionModel().getSelectedItem();
        if (p != null) {
            persondata.remove(p);
            adresser.clear();
            persontabel.refresh();
            adresseliste.refresh();
        }
    }

    @FXML
    void museklikperson(MouseEvent event) {
        // Klik i persontabelvinduet
        // Rediger person
        if (event.getButton().equals(MouseButton.PRIMARY) && event.getClickCount() == 2) {
            Person p = persontabel.getSelectionModel().getSelectedItem();
            if (p != null)
                redigerPerson(p);
        }
        // når en person vælges vises personens adresser
        else if (event.getButton().equals(MouseButton.PRIMARY) && event.getClickCount() == 1) {
            Person p = persontabel.getSelectionModel().getSelectedItem();
            if (p != null)
                adresser.setAll(p.getAdresser());
        }
        // Opret ny Person
        else if (event.getButton().equals(MouseButton.SECONDARY) && event.getClickCount() == 1) {
            nyPerson();
        }
    }

    private void redigerPerson(Person p) {
        Dialog<ButtonType> dialogvindue = new Dialog();
        dialogvindue.setTitle("Rediger person");
        dialogvindue.setHeaderText("Person");
        dialogvindue.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);
        TextField idfelt = new TextField();
        TextField navnefelt = new TextField();
        VBox box = new VBox(idfelt, navnefelt);
        dialogvindue.getDialogPane().setContent(box);

        idfelt.setText(p.getId());
        navnefelt.setText(p.getNavn());

        Optional<ButtonType> knap = dialogvindue.showAndWait();

        if (knap.get() == ButtonType.OK) {
            p.setId(idfelt.getText());
            p.setNavn(navnefelt.getText());
            persontabel.refresh();
        }
    }

    private void nyPerson() {
        Dialog<ButtonType> dialogvindue = new Dialog();
        dialogvindue.setTitle("Opret ny person");
        dialogvindue.setHeaderText("Person");
        dialogvindue.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);
        TextField idfelt = new TextField();
        TextField navnefelt = new TextField();
        VBox box = new VBox(idfelt, navnefelt);
        dialogvindue.getDialogPane().setContent(box);

        Optional<ButtonType> knap = dialogvindue.showAndWait();

        if (knap.get() == ButtonType.OK) {
            Person p = new Person(Integer.parseInt(idfelt.getText()), navnefelt.getText());
            persondata.add(p);
            persontabel.refresh();
        }
    }

    @FXML
    void museklikadresse(MouseEvent event) {
        // Klik i adressevinduet
        // Ny adresse
        if (event.getButton().equals(MouseButton.SECONDARY) && event.getClickCount() == 1) {
            nyAdresse();
        } else if (event.getButton().equals(MouseButton.PRIMARY) && event.getClickCount() == 2) {
            redigerAdresse();
        }
    }

    private void nyAdresse() {
        // Check om der er markeret en person til adressen. Hvis ikke giv fejl.
        Person p = persontabel.getSelectionModel().getSelectedItem();
        if (p == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Du skal først vælge en person, som adressen skal knyttes til");
            alert.showAndWait();
        }
        else {
            Dialog<ButtonType> dialogvindue = new Dialog();
            dialogvindue.setTitle("Ny adresse");
            dialogvindue.setHeaderText("Adresse");
            dialogvindue.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);
            TextField vejfelt = new TextField();
            TextField nrfelt = new TextField();
            VBox box = new VBox(vejfelt, nrfelt);
            dialogvindue.getDialogPane().setContent(box);

            Optional<ButtonType> knap = dialogvindue.showAndWait();

            if (knap.get() == ButtonType.OK) {
                // Opret ny adresse og tilkny den til valgte person
                Adresse a = new Adresse(vejfelt.getText(), nrfelt.getText());
                p.addAdresse(a);
                adresser.add(a);
                adresseliste.refresh();
            }
        }
    }

    private void redigerAdresse() {
        Adresse a = adresseliste.getSelectionModel().getSelectedItem();

        if (a != null) {
            Dialog<ButtonType> dialogvindue = new Dialog();
            dialogvindue.setTitle("Rediger adresse");
            dialogvindue.setHeaderText("Adresse");
            dialogvindue.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);
            TextField vejfelt = new TextField();
            TextField nrfelt = new TextField();
            VBox box = new VBox(vejfelt, nrfelt);
            dialogvindue.getDialogPane().setContent(box);

            vejfelt.setText(a.getVej());
            nrfelt.setText(a.getNr());

            Optional<ButtonType> knap = dialogvindue.showAndWait();

            if (knap.get() == ButtonType.OK) {
                a.setVej(vejfelt.getText());
                a.setNr(nrfelt.getText());
                adresseliste.refresh();
            }
        }
    }

    // Hjælpe metoder til at indlæse og gemme objekter
    // gemData kaldes fra applikationen når programmet lukker
    public void gemData() throws IOException {
        skrivObjekter(persondata);
    }

    private void skrivObjekter(ObservableList<Person> personer) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream("minfil.txt");
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);

        // Udskriv først antal poster til filen - så står det i filen hvor mange poster der skal læses ind.
        objectOutputStream.writeInt(personer.size());
        for (Person p : personer)
            objectOutputStream.writeObject(p);

        System.out.println("Der er udskrevet "+personer.size()+" poster.\n");

        objectOutputStream.flush();
        objectOutputStream.close();
    }

    private ObservableList<Person> læsObjekter() throws IOException, ClassNotFoundException {
        ObservableList<Person> liste = FXCollections.observableArrayList();
        FileInputStream fileInputStream = new FileInputStream("minfil.txt");
        ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);

        // Først læser vi antallet af poster ind. Derefter ved vi hvor mange poster der skal læses.
        System.out.println("Personer læses ind:");
        int antal = objectInputStream.readInt();
        for (int i=0; i<antal; ++i) {
            Person p = (Person)objectInputStream.readObject();
            System.out.println(p);
            liste.add(p);
        }
        System.out.println("Der er indlæst "+antal+" poster.\n");

        objectInputStream.close();
        return (ObservableList<Person>) liste;
    }

}
