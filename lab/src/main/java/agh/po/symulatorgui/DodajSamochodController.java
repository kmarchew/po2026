package agh.po.symulatorgui;

import agh.po.symulator.Pozycja;
import agh.po.symulator.RodzajSilnika;
import agh.po.symulator.Samochod;
import agh.po.symulator.Silnik;
import agh.po.symulator.SkrzyniaBiegow;
import agh.po.symulator.Sprzeglo;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class DodajSamochodController {

    private SamochodController mainController;

    @FXML private TextField modelTextField;
    @FXML private TextField registrationTextField;
    @FXML private TextField maxSpeedTextField;
    @FXML private ComboBox<RodzajSilnika> engineComboBox;
    @FXML private ComboBox<Integer> gearsComboBox;
    @FXML private Button confirmButton;
    @FXML private Button cancelButton;

    public void setMainController(SamochodController mainController) {
        this.mainController = mainController;
    }

    @FXML
    public void initialize() {
        engineComboBox.getItems().addAll(RodzajSilnika.values());
        engineComboBox.getSelectionModel().selectFirst();

        gearsComboBox.getItems().addAll(5, 6);
        gearsComboBox.getSelectionModel().selectFirst();
    }

    @FXML
    private void onConfirmButton() {
        String model = modelTextField.getText().trim();
        if (model.isEmpty()) {
            pokazBlad("Podaj model samochodu.");
            return;
        }

        String nrRejest = registrationTextField.getText().trim();
        if (nrRejest.isEmpty()) {
            pokazBlad("Podaj numer rejestracyjny.");
            return;
        }

        if (mainController != null && mainController.czyIstniejeNrRejest(nrRejest)) {
            pokazBlad("Samochód o numerze rejestracyjnym \"" + nrRejest + "\" już istnieje na liście.");
            return;
        }

        double predkoscMax;
        try {
            predkoscMax = Double.parseDouble(maxSpeedTextField.getText().trim());
        } catch (NumberFormatException e) {
            pokazBlad("Prędkość maksymalna musi być poprawną liczbą.");
            return;
        }

        if (predkoscMax <= 0) {
            pokazBlad("Prędkość maksymalna musi być większa od zera.");
            return;
        }

        RodzajSilnika wybranySilnik = engineComboBox.getValue();
        Integer liczbaBiegow = gearsComboBox.getValue();
        if (wybranySilnik == null || liczbaBiegow == null) {
            pokazBlad("Wybierz silnik oraz liczbę biegów.");
            return;
        }

        Silnik silnik = wybranySilnik.utworz();
        Sprzeglo sprzeglo = new Sprzeglo("Sprzęgło standard", 12.0, 700.0, "LuK", "Standard");
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow(
                "Manual " + liczbaBiegow, 60.0, 3000.0, "Getrag", liczbaBiegow + "MT", liczbaBiegow, sprzeglo);

        Samochod nowy = new Samochod(nrRejest, model, predkoscMax, silnik, skrzynia, new Pozycja(60.0, 60.0));

        if (mainController != null) {
            mainController.dodajSamochod(nowy);
        }
        zamknijOkno();
    }

    @FXML
    private void onCancelButton() {
        zamknijOkno();
    }

    private void zamknijOkno() {
        Stage stage = (Stage) cancelButton.getScene().getWindow();
        stage.close();
    }

    private void pokazBlad(String wiadomosc) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd danych");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }
}
