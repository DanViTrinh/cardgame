package no.ntnu.idatg2001.cardgame;


import javafx.animation.TranslateTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.Duration;
import no.ntnu.idatg2001.cardgame.core.DeckOfCards;
import no.ntnu.idatg2001.cardgame.core.PlayingCard;

import java.io.InputStream;
import java.net.URL;
import java.util.Collection;
import java.util.Objects;
import java.util.ResourceBundle;

public class CardgameController implements Initializable {
    private boolean dealHandClicked = false;
    private DeckOfCards deckOfCards;

    @FXML
    private Button dealHandButton;



    @FXML
    private ImageView back2,back3,back4,back5,back6;

    @FXML
    private ImageView card1Place,card2Place,card3Place,card4Place,card5Place;

    @FXML
    private Image card1,card2,card3,card4,card5;



    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {


    }

    public void checkHandEvent(ActionEvent e){
        deckOfCards = new DeckOfCards();
        Collection<PlayingCard> cards = deckOfCards.dealHand(5);
        card1 = new Image(getClass().getResourceAsStream("images/cards/back/red.png"));
        card1Place.setImage(card1);
    }


    public void dealHandAnimation(ActionEvent e){
        dealHandButton.setDisable(true);
        int firstCardDuration = 300;
        int delay = 100;
        moveCard(back6,0,-340,firstCardDuration);
        moveCard(back5,150,-340,firstCardDuration+delay);
        moveCard(back4,150*2,-340,firstCardDuration+delay);
        moveCard(back3,150*3,-340,firstCardDuration+delay);
        moveCard(back2,150*4,-340,firstCardDuration+delay);
        dealHandClicked = true;


    }


    private void moveCard(ImageView card, int x,int y,int durationMillis){
        TranslateTransition translate = new TranslateTransition();
        translate.setNode(card);
        translate.setDuration(Duration.millis(durationMillis));
        translate.setByX(x);
        translate.setByY(y);
        translate.play();
    }
}