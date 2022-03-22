package no.ntnu.idatg2001.cardgame;


import javafx.animation.FadeTransition;
import javafx.animation.RotateTransition;
import javafx.animation.TranslateTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.transform.Rotate;
import javafx.util.Duration;
import no.ntnu.idatg2001.cardgame.core.DeckOfCards;
import no.ntnu.idatg2001.cardgame.core.PlayingCard;

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.net.URL;
import java.util.*;
import java.util.stream.Collectors;

public class CardgameController implements Initializable {
    private DeckOfCards deckOfCards;

    @FXML
    private Button dealHandButton;

    @FXML
    private Button checkHandButton;

    @FXML
    private ImageView back2,back3,back4,back5,back6;

    @FXML
    private ImageView card1Place,card2Place,card3Place,card4Place,card5Place;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {


    }

    public void checkHandEvent(ActionEvent e) throws FileNotFoundException{
        setCardPlaces();
        rotateCards();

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
        checkHandButton.setDisable(false);


    }

    //animations
    private void rotateCards(){
        RotateTransition card1 = new RotateTransition();
        RotateTransition card2 = new RotateTransition();
        RotateTransition card3 = new RotateTransition();
        RotateTransition card4 = new RotateTransition();
        RotateTransition card5 = new RotateTransition();

        RotateTransition back6 = new RotateTransition();
        RotateTransition back5 = new RotateTransition();
        RotateTransition back4 = new RotateTransition();
        RotateTransition back3 = new RotateTransition();
        RotateTransition back2 = new RotateTransition();


        card1.setNode(card1Place);
        card2.setNode(card2Place);
        card3.setNode(card3Place);
        card4.setNode(card4Place);
        card5.setNode(card5Place);

        back6.setNode(this.back6);
        back6.setNode(this.back5);
        back6.setNode(this.back4);
        back6.setNode(this.back3);
        back6.setNode(this.back2);


        card1.setDuration(Duration.millis(1000));
        card1.setByAngle(60);

        card2.setDuration(Duration.millis(1000));
        card2.setByAngle(60);


        card1.play();
        card2.playFromStart();

        /*
        cheesy idea but make card2 fade from 1 to 1 in the duration it takes for card1 animation to run
         */





    }


    private void rotateCardsTrash(){
        card1Place.setVisible(false);
        //rotateOneCard(card1Place,1000,-90);
        //rotateOneCard(back6,1000,90);
        //card1Place.setVisible(true);
        //rotateOneCard(card1Place,1000,90);


        /*
        rotateOneCard(back6,1000,90);



        hideCard(card1Place,false);
        rotateOneCard(card1Place,1000,90);


         */
    }

    private void rotateOneCard(ImageView card, int durationMillis,int angle){
        RotateTransition rotate  = new RotateTransition();


        rotate.setNode(card);

        rotate.setDuration(Duration.millis(durationMillis));

        rotate.setByAngle(angle);

        rotate.setAxis(Rotate.Y_AXIS);
        rotate.play();
    }

    /**
     * @deprecated use ImageView.setVisible instead
     * @param card
     * @param hideCard
     */
    private void hideCard(ImageView card,boolean hideCard){
        FadeTransition fade = new FadeTransition();
        fade.setNode(card);
        //lowest number is 0.1
        fade.setDuration(Duration.millis(2000));
        if(hideCard){
            fade.setFromValue(1);
            fade.setToValue(0);
        } else {
            fade.setFromValue(0);
            fade.setToValue(1);
        }
        fade.play();
    }


    private void moveCard(ImageView card, int x,int y,int durationMillis){
        TranslateTransition translate = new TranslateTransition();
        translate.setNode(card);
        translate.setDuration(Duration.millis(durationMillis));
        translate.setByX(x);
        translate.setByY(y);
        translate.play();
    }

    private void setCardPlaces() throws FileNotFoundException{
        deckOfCards = new DeckOfCards();
        List<PlayingCard> cards = deckOfCards.dealHand(5).stream().collect(Collectors.toList());

        card1Place.setImage(getImageFromCard(cards.get(0)));
        card2Place.setImage(getImageFromCard(cards.get(1)));
        card3Place.setImage(getImageFromCard(cards.get(2)));
        card4Place.setImage(getImageFromCard(cards.get(3)));
        card5Place.setImage(getImageFromCard(cards.get(4)));
    }

    private Image getImageFromCard(PlayingCard card) throws FileNotFoundException {
        Image imageFound;
        char suit = card.getSuit();
        int face = card.getFace();
        switch (suit){
            case 'C':
                imageFound =
                        new Image(Objects.requireNonNull(getClass().getResourceAsStream
                                ("images/cards/front/clubs/clubs_" + face + ".png")));
                break;
            case 'D':
                imageFound =
                        new Image(Objects.requireNonNull(getClass().getResourceAsStream
                                ("images/cards/front/diamonds/diamonds_" + face + ".png")));
                break;
            case 'H':
                imageFound =
                        new Image(Objects.requireNonNull(getClass().getResourceAsStream
                                ("images/cards/front/hearts/hearts_" + face + ".png")));
                break;
            case 'S':
                imageFound =
                        new Image(Objects.requireNonNull(getClass().getResourceAsStream
                                ("images/cards/front/spades/spades_" + face + ".png")));
                break;
            default:
                imageFound =null;
        }

        if(imageFound !=null){
            return imageFound;
        } else {
            throw new FileNotFoundException("The image was not found");
        }
    }



}