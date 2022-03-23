package no.ntnu.idatg2001.cardgame;


import javafx.animation.FadeTransition;
import javafx.animation.RotateTransition;
import javafx.animation.TranslateTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.Axis;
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
    private RotateTransition rotate;

    private TranslateTransition dealHandTranslate;
    private TranslateTransition returnHandTranslate;
    private boolean animationFinished = false;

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
        checkHandButton.setDisable(true);
        setCardPlaces();
        rotateCards();
        /*
        rotate.setOnFinished((finish) -> {
            dealHandButton.setDisable(false);
        });
*/


    }

    public void dealHandEvent(ActionEvent e){
        dealHandButton.setDisable(true);
        checkHandButton.setDisable(false);
        if(returnHandTranslate != null){

            returnDeckAnimation();


            if(animationFinished){
                dealHandAnimation();
            }
            /*
            System.out.println("goodBye");
            returnHandTranslate.setOnFinished((finish) -> {
                System.out.println("lksadjflkjdsf");
                dealHandAnimation();
            });

             */


        } else {
            System.out.println("hello ");
            dealHandAnimation();
        }

        //dealHandAnimation();
        checkHandButton.setDisable(false);
    }

    private void dealHandAnimation(){
        int firstCardDuration = 300;
        int delay = 100;
        dealHandTranslate = new TranslateTransition();
        moveCard(back6,0,-340,firstCardDuration);
        moveCard(back5,150,-340,firstCardDuration+delay);
        moveCard(back4,150*2,-340,firstCardDuration+delay);
        moveCard(back3,150*3,-340,firstCardDuration+delay);
        moveCard(back2,150*4,-340,firstCardDuration+delay);
    }

    private void returnDeckAnimation(){
        reverseRotateAnimation();

        int firstCardDuration = 200;
        // tweak delay and delay scalar , firstCardDuration
        int delay = 150;
        rotate.setOnFinished((finish) -> {
            moveCard(back6,0,340,firstCardDuration + delay);
            moveCard(back5,-150,340,firstCardDuration + 2*delay);
            moveCard(back4,-150*2,340,firstCardDuration + 3*delay);
            moveCard(back3,-150*3,340,firstCardDuration + 4*delay);
            moveCard(back2,-150*4,340,firstCardDuration +5*delay);
        });

        animationFinished = true;
    }

    private void reverseRotateAnimation(){
        rotateOneSetOfCardsReverse(card1Place,back6);
        rotateOneSetOfCardsReverse(card2Place,back5);
        rotateOneSetOfCardsReverse(card3Place,back4);
        rotateOneSetOfCardsReverse(card4Place,back3);
        rotateOneSetOfCardsReverse(card5Place,back2);

    }

    private void rotateOneSetOfCardsReverse
            (ImageView frontCard, ImageView backCard){
        int duration = 200;
        rotateSingleCard(frontCard,duration,90);
        rotate.play();

        rotate.setOnFinished((halfRotation) -> {
            frontCard.setVisible(false);
            backCard.setVisible(true);
            rotateSingleCard(backCard,duration,90);
            rotate.play();
        });



    }
    private void moveCard(ImageView card, int x,int y
            ,int durationMillis){
        returnHandTranslate= new TranslateTransition();
        returnHandTranslate.setNode(card);
        returnHandTranslate.setDuration(Duration.millis(durationMillis));
        returnHandTranslate.setByX(x);
        returnHandTranslate.setByY(y);
        returnHandTranslate.play();


    }





    //animations


    private void rotateCards(){
        rotateOneSetOfCards(card1Place,back6);
        rotateOneSetOfCards(card2Place,back5);
        rotateOneSetOfCards(card3Place,back4);
        rotateOneSetOfCards(card4Place,back3);
        rotateOneSetOfCards(card5Place,back2);
    }



    private void rotateOneSetOfCards(ImageView frontCard, ImageView backCard){
        int duration = 200;
        frontCard.setVisible(false);
        rotateSingleCard(frontCard,duration,-90);
        rotate.play();
        rotateSingleCard(backCard,duration,90);
        rotate.play();

        rotate.setOnFinished((halfRotation) -> {
            backCard.setVisible(false);
            frontCard.setVisible(true);
            rotateSingleCard(frontCard,duration,90);
            rotate.play();
            dealHandButton.setDisable(false);
        });

    }

    private void rotateSingleCard(ImageView card,int durationMillis,int angle){
        rotate = new RotateTransition();
        rotate.setNode(card);
        rotate.setDuration(Duration.millis(durationMillis));
        rotate.setByAngle(angle);
        rotate.setAxis(Rotate.Y_AXIS);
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