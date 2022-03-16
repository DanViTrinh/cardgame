package no.ntnu.idatg2001.cardgame;


import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class CardgameController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}