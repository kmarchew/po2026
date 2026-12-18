package agh.po.symulatorgui;

import agh.po.symulator.*;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class SamochodController implements SamochodListener {

    // --- Aktywny model i lista samochodów ---
    private Samochod samochod;
    private ObservableList<Samochod> samochody = FXCollections.observableArrayList();
    private String aktualnaSciezkaIkony;

    // --- Górny pasek: wybór i zarządzanie samochodami ---
    @FXML private ComboBox<Samochod> carComboBox;
    @FXML private Button removeCarButton;

    // --- Panel Samochód ---
    @FXML private TextField modelTextField;
    @FXML private TextField plateTextField;
    @FXML private TextField weightTextField;
    @FXML private TextField speedTextField;
    @FXML private TextField engineRunningTextField;
    @FXML private Button startButton;
    @FXML private Button stopButton;

    // --- Panel Skrzynia Biegów (pola własne + z Komponent) ---
    @FXML private TextField gearboxNameTextField;
    @FXML private TextField gearboxPriceTextField;
    @FXML private TextField gearboxWeightTextField;
    @FXML private TextField gearTextField;
    @FXML private Button gearUpButton;
    @FXML private Button gearDownButton;

    // --- Panel Silnik (pola własne + z Komponent) ---
    @FXML private TextField engineNameTextField;
    @FXML private TextField enginePriceTextField;
    @FXML private TextField engineWeightTextField;
    @FXML private TextField rpmTextField;
    @FXML private Button gasUpButton;
    @FXML private Button gasDownButton;

    // --- Panel Sprzęgło (pola własne + z Komponent) ---
    @FXML private TextField clutchNameTextField;
    @FXML private TextField clutchPriceTextField;
    @FXML private TextField clutchWeightTextField;
    @FXML private TextField clutchStateTextField;
    @FXML private Button clutchPressButton;
    @FXML private Button clutchReleaseButton;

    // --- Mapa i ikona samochodu ---
    @FXML private Pane mapPane;
    @FXML private ImageView carImageView;
    @FXML private Button driveButton;

    @Override
    public void update() {
        Platform.runLater(() -> refresh());
    }

    private void ustawAktywny(Samochod nowy) {
        if (samochod != null) {
            samochod.removeListener(this);
        }
        samochod = nowy;
        if (samochod != null) {
            samochod.addListener(this);
        }
        refresh();
    }

    @FXML
    public void initialize() {
        // 1. Wczytanie domyślnej ikony samochodu
        URL imageUrl = getClass().getResource("/images/car1.png");
        if (imageUrl != null && carImageView != null) {
            carImageView.setImage(new Image(imageUrl.toExternalForm()));
        }

        // 2. Utworzenie przykładowych samochodów
        Samochod ford = new Samochod(
                "KK 24151", "Ford Focus", 165.0,
                new Silnik("1.5 Ecoboost", 300.0, 36000.0, "Ford", "169A4000", 6000),
                new SkrzyniaBiegow("Manual 6", 85.0, 2500.0, "Ford", "C514", 5,
                        new Sprzeglo("Sprzęgło standard", 12.0, 600.0, "Volvo", "V1")),
                new Pozycja(50.0, 60.0)
        );

        Samochod audi = new Samochod(
                "KR 67890", "Audi A4", 250.0,
                new Silnik("3.0 V6 TFSI", 1850.0, 18000.0, "Audi", "CREC", 7000),
                new SkrzyniaBiegow("S-Tronic 6", 55.0, 7500.0, "ZF", "6HP", 6,
                        new Sprzeglo("Sprzęgło sport", 12.0, 1500.0, "Sachs", "Performance")),
                new Pozycja(80.0, 80.0)
        );

        samochody.addAll(ford, audi);

        if (carComboBox != null) {
            carComboBox.setItems(samochody);
            carComboBox.setOnAction(event ->
                    ustawAktywny(carComboBox.getSelectionModel().getSelectedItem()));
            carComboBox.getSelectionModel().selectFirst();
            ustawAktywny(carComboBox.getSelectionModel().getSelectedItem());
        } else {
            ustawAktywny(ford);
        }

        // 3. Kliknięcie na mapie ustawia nowy cel jazdy
        if (mapPane != null) {
            mapPane.setOnMouseClicked(event -> {
                if (samochod != null) {
                    Pozycja cel = new Pozycja(event.getX(), event.getY());
                    samochod.jedzDo(cel);
                }
            });
        }
    }

    // --- Akcje samochodu (bez ręcznego refresh()) ---

    @FXML
    private void onStartButton() {
        if (samochod == null) return;
        samochod.wlacz();
    }

    @FXML
    private void onStopButton() {
        if (samochod == null) return;
        samochod.wylacz();
    }

    // --- Akcje skrzyni biegów (z obsługą wyjątków w Alert) ---

    @FXML
    private void onGearUpButton() {
        if (samochod == null) return;
        try {
            samochod.zwiekszBieg();
        } catch (SamochodException e) {
            pokazBlad(e.getMessage());
        }
    }

    @FXML
    private void onGearDownButton() {
        if (samochod == null) return;
        try {
            samochod.zmniejszBieg();
        } catch (SamochodException e) {
            pokazBlad(e.getMessage());
        }
    }

    // --- Akcje silnika (gaz) ---

    @FXML
    private void onGasUpButton() {
        if (samochod == null) return;
        samochod.zwiekszObroty();
    }

    @FXML
    private void onGasDownButton() {
        if (samochod == null) return;
        samochod.zmniejszObroty();
    }

    // --- Akcje sprzęgła ---

    @FXML
    private void onClutchPressButton() {
        if (samochod == null) return;
        samochod.wcisnijSprzeglo();
    }

    @FXML
    private void onClutchReleaseButton() {
        if (samochod == null) return;
        samochod.zwolnijSprzeglo();
    }

    // --- Zadanie dodatkowe: jazda w stronę celu ---

    @FXML
    private void onDriveButton() {
        if (samochod == null) return;
        samochod.jedzDo(new Pozycja(300.0, 220.0));
    }

    // --- Dodawanie i usuwanie samochodu ---

    @FXML
    private void onAddCarButton() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("dodaj-samochod-view.fxml"));
        Stage stage = new Stage();
        stage.setScene(new Scene(loader.load()));
        stage.setTitle("Dodaj nowy samochód");
        DodajSamochodController ctrl = loader.getController();
        ctrl.setMainController(this);
        stage.show();
    }

    public void dodajSamochod(Samochod nowy) {
        samochody.add(nowy);
        if (carComboBox != null) {
            carComboBox.getSelectionModel().select(nowy);
        }
        ustawAktywny(nowy);
    }

    public boolean czyIstniejeNrRejest(String nrRejest) {
        for (Samochod s : samochody) {
            if (s.getNrRejest().equalsIgnoreCase(nrRejest)) {
                return true;
            }
        }
        return false;
    }

    @FXML
    private void onDeleteCarButton() {
        if (samochod == null) return;
        Samochod doUsuniecia = samochod;
        doUsuniecia.wylacz();
        doUsuniecia.interrupt();
        samochody.remove(doUsuniecia);

        if (!samochody.isEmpty()) {
            if (carComboBox != null) {
                carComboBox.getSelectionModel().selectFirst();
                ustawAktywny(carComboBox.getSelectionModel().getSelectedItem());
            } else {
                ustawAktywny(samochody.get(0));
            }
        } else {
            ustawAktywny(null);
        }
    }

    // --- Odświeżanie całego widoku na podstawie modelu ---

    private void refresh() {
        if (samochod == null) {
            wyczyscPola();
            if (carImageView != null) carImageView.setVisible(false);
            return;
        }

        if (carImageView != null) {
            carImageView.setVisible(true);
            aktualizujIkoneSamochodu();
        }

        // 1. Dane ogólne samochodu
        setTextIfPresent(modelTextField, samochod.getModel());
        setTextIfPresent(plateTextField, samochod.getNrRejest());
        setTextIfPresent(weightTextField, String.format("%.1f", samochod.getWaga()));
        setTextIfPresent(speedTextField, String.format("%.1f", samochod.getAktPredkosc()));
        setTextIfPresent(engineRunningTextField, samochod.isStanWlaczenia() ? "Włączony" : "Wyłączony");

        // 2. Komponent: Skrzynia biegów
        SkrzyniaBiegow skrzynia = samochod.getSkrzynia();
        uzupelnijPolaKomponentu(skrzynia, gearboxNameTextField, gearboxPriceTextField, gearboxWeightTextField);
        setTextIfPresent(gearTextField, String.valueOf(skrzynia.getAktBieg()));

        // 3. Komponent: Silnik
        Silnik silnik = samochod.getSilnik();
        uzupelnijPolaKomponentu(silnik, engineNameTextField, enginePriceTextField, engineWeightTextField);
        setTextIfPresent(rpmTextField, String.valueOf(silnik.getObroty()));

        // 4. Komponent: Sprzęgło
        Sprzeglo sprzeglo = skrzynia.getSprzeglo();
        uzupelnijPolaKomponentu(sprzeglo, clutchNameTextField, clutchPriceTextField, clutchWeightTextField);
        setTextIfPresent(clutchStateTextField, sprzeglo.isStanSprzegla() ? "Wciśnięte" : "Zwolnione");

        // 5. Pozycja ikony na mapie
        if (carImageView != null && samochod.getAktPozycja() != null) {
            carImageView.setTranslateX(samochod.getAktPozycja().getX());
            carImageView.setTranslateY(samochod.getAktPozycja().getY());
        }
    }

    private void aktualizujIkoneSamochodu() {
        String sciezkaIkony = "/images/car2.png";
        String modelLower = samochod.getModel().toLowerCase();

        if (modelLower.contains("ford")) {
            sciezkaIkony = "/images/car4.png";
        } else if (modelLower.contains("audi")) {
            sciezkaIkony = "/images/car1.png";
        }

        if (sciezkaIkony.equals(aktualnaSciezkaIkony)) {
            return;
        }

        URL imageUrl = getClass().getResource(sciezkaIkony);
        if (imageUrl == null) {
            imageUrl = getClass().getResource("/images/car1.png");
        }
        if (imageUrl != null) {
            carImageView.setImage(new Image(imageUrl.toExternalForm()));
            aktualnaSciezkaIkony = sciezkaIkony;
        }
    }

    private void setTextIfPresent(TextField field, String text) {
        if (field != null) {
            field.setText(text);
        }
    }

    private void uzupelnijPolaKomponentu(Komponent k, TextField nazwa, TextField cena, TextField waga) {
        setTextIfPresent(nazwa, k.getNazwa());
        setTextIfPresent(cena, String.format("%.2f", k.getCena()));
        setTextIfPresent(waga, String.format("%.1f", k.getWaga()));
    }

    private void wyczyscPola() {
        TextField[] wszystkiePola = {
                modelTextField, plateTextField, weightTextField, speedTextField, engineRunningTextField,
                gearboxNameTextField, gearboxPriceTextField, gearboxWeightTextField, gearTextField,
                engineNameTextField, enginePriceTextField, engineWeightTextField, rpmTextField,
                clutchNameTextField, clutchPriceTextField, clutchWeightTextField, clutchStateTextField
        };
        for (TextField tf : wszystkiePola) {
            if (tf != null) tf.clear();
        }
    }

    // --- Okno dialogowe z błędem ---

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }
}