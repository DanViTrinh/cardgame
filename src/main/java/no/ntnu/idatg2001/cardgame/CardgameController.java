package no.ntnu.idatg2001.cardgame;


import javafx.animation.PauseTransition;
import javafx.animation.RotateTransition;
import javafx.animation.SequentialTransition;
import javafx.animation.TranslateTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.transform.Rotate;
import javafx.util.Duration;

import no.ntnu.idatg2001.cardgame.core.HandOfCards;
import no.ntnu.idatg2001.cardgame.core.PlayingCard;

import java.io.FileNotFoundException;

import java.util.*;

public class CardgameController {

    private HandOfCards handOfCards;

    @FXML
    private Button dealHandButton;

    @FXML
    private Button checkHandButton;

    // Image views
    @FXML
    private ImageView back2,back3,back4,back5,back6;

    @FXML
    private ImageView card1Place,card2Place,card3Place,card4Place,card5Place;

    // Text fields
    @FXML
    private TextField sumOfFacesField;

    @FXML
    private TextField flushField;

    @FXML
    private TextField queenOfSpadesField;

    @FXML
    private TextField cardsOfHeartsField;

// deal hand event
    public void dealHandEvent(ActionEvent e){
        dealHandButton.setDisable(true);

        int firstCardDuration = 300;
        int delay = 100;
        oneCardAnimation(card1Place,back6,0,-340,300,firstCardDuration);
        oneCardAnimation(card2Place,back5,150,-340,300+delay*2,firstCardDuration+delay);
        oneCardAnimation(card3Place,back4,2*150,-340,300+delay*3,firstCardDuration +2*delay);
        oneCardAnimation(card4Place,back3,3*150,-340,300+delay*4,firstCardDuration + 3*delay);
        oneCardAnimation(card5Place,back2,4*150,-340,300+delay*5,firstCardDuration + 4*delay);

    }

    private void oneCardAnimation(ImageView frontCard, ImageView backCard
            , int x, int y, int durationIn, int durationOut){

        int rotateDuration = 200;
        // rotates front to hide card
        RotateTransition rotateFrontCard = new RotateTransition();
        rotateFrontCard.setNode(frontCard);
        rotateFrontCard.setDuration(Duration.millis(rotateDuration));
        rotateFrontCard.setAxis(Rotate.Y_AXIS);
        rotateFrontCard.setByAngle(-90);

        // rotates back to hide card
        RotateTransition rotateBackCard = new RotateTransition();
        rotateBackCard.setNode(backCard);
        rotateBackCard.setDuration(Duration.millis(rotateDuration));
        rotateBackCard.setAxis(Rotate.Y_AXIS);
        rotateBackCard.setByAngle(-90);

        // Gets card back
        TranslateTransition translate = new TranslateTransition();
        translate.setNode(backCard);
        translate.setDuration(Duration.millis(durationIn));
        translate.setByX(-x);
        translate.setByY(-y);

        // gets card out
        TranslateTransition dealOutTranslate = new TranslateTransition();
        dealOutTranslate.setNode(backCard);
        dealOutTranslate.setDuration(Duration.millis(durationOut));
        dealOutTranslate.setByX(x);
        dealOutTranslate.setByY(y);

        //Pause transition
        PauseTransition pauseTransition = new PauseTransition();
        pauseTransition.setDuration(Duration.millis(600));

        //sequenced animation
        SequentialTransition seqTransition;
        if(handOfCards != null){
            seqTransition =
                    new SequentialTransition(rotateFrontCard,rotateBackCard,translate,
                            pauseTransition,
                            dealOutTranslate);

        } else {
            seqTransition = new SequentialTransition(dealOutTranslate);

        }
        seqTransition.play();

        if(frontCard.equals(card5Place)){
            seqTransition.setOnFinished(finish -> checkHandButton.setDisable(false));
        }

    }

    //check hand Event
    public void checkHandEvent(ActionEvent e) throws FileNotFoundException{
        checkHandButton.setDisable(true);
        setCardPlaces();
        checkOneCardAnimation(card1Place,back6);
        checkOneCardAnimation(card2Place,back5);
        checkOneCardAnimation(card3Place,back4);
        checkOneCardAnimation(card4Place,back3);
        checkOneCardAnimation(card5Place,back2);

    }

    private void checkOneCardAnimation(ImageView frontCard,ImageView backCard){
        int duration = 200;
        // rotate front card from 0
        RotateTransition rotateFrontCardFrom0 = new RotateTransition();
        rotateFrontCardFrom0.setNode(frontCard);
        rotateFrontCardFrom0.setDuration(Duration.millis(duration));
        rotateFrontCardFrom0.setAxis(Rotate.Y_AXIS);
        rotateFrontCardFrom0.setByAngle(-90);

        //rotate front card from -90
        RotateTransition rotateFrontCardFrom90 = new RotateTransition();
        rotateFrontCardFrom90.setNode(frontCard);
        rotateFrontCardFrom90.setDuration(Duration.millis(duration));
        rotateFrontCardFrom90.setAxis(Rotate.Y_AXIS);
        rotateFrontCardFrom90.setByAngle(90);

        //Rotate back card
        RotateTransition rotateBackCard = new RotateTransition();
        rotateBackCard.setNode(backCard);
        rotateBackCard.setDuration(Duration.millis(duration));
        rotateBackCard.setAxis(Rotate.Y_AXIS);
        rotateBackCard.setByAngle(90);

        //sequence
        SequentialTransition seqTransition;
        if(sumOfFacesField.getText().length() == 0){
            seqTransition =
                    new SequentialTransition(rotateFrontCardFrom0
                            ,rotateBackCard,rotateFrontCardFrom90);
        } else {
            seqTransition = new SequentialTransition(rotateBackCard,rotateFrontCardFrom90);
        }
        seqTransition.play();

        seqTransition.setOnFinished(finish -> {
            dealHandButton.setDisable(false);
            setSumOfFacesField();
            setFlushField();
            setQueenOfSpadesField();
            setCardsOfHeartsField();
        });
    }

    private void setCardPlaces() throws FileNotFoundException{
        handOfCards = new HandOfCards(5);
        List<PlayingCard> cards = new ArrayList<>(handOfCards.getCards());

        card1Place.setImage(getImageFromCard(cards.get(0)));
        card2Place.setImage(getImageFromCard(cards.get(1)));
        card3Place.setImage(getImageFromCard(cards.get(2)));
        card4Place.setImage(getImageFromCard(cards.get(3)));
        card5Place.setImage(getImageFromCard(cards.get(4)));
    }

    // setting text fields
    private void setSumOfFacesField(){
        int sumOfFaces = handOfCards.getSumOfFaces();
        sumOfFacesField.setText(String.valueOf(sumOfFaces));
    }

    private void setFlushField(){
        boolean flush = handOfCards.checkFor5cardFlush();
        String text = flush ? "yes":"no";
        flushField.setText(text);
    }

    private void setQueenOfSpadesField(){
        boolean queenOfSpades = handOfCards.checkQueenOfSpades();
        String text = queenOfSpades ? "yes":"no";
        queenOfSpadesField.setText(text);
    }

    private void setCardsOfHeartsField(){
        List<PlayingCard> heartsFound = handOfCards.getAllHearts();
        StringBuilder text = new StringBuilder();
        heartsFound.forEach(h -> text.append(h.getAsString() +" "));
        if(text.isEmpty()){
            text.append("No hearts");
        }
        cardsOfHeartsField.setText(text.toString());
    }



    // general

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