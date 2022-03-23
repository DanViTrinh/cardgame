package no.ntnu.idatg2001.cardgame;


import javafx.animation.RotateTransition;
import javafx.animation.SequentialTransition;
import javafx.animation.TranslateTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.transform.Rotate;
import javafx.util.Duration;
import no.ntnu.idatg2001.cardgame.core.DeckOfCards;
import no.ntnu.idatg2001.cardgame.core.PlayingCard;

import java.io.FileNotFoundException;
import java.net.URL;
import java.util.*;
import java.util.stream.Collectors;

public class CardgameController implements Initializable {
    private DeckOfCards deckOfCards;
    private RotateTransition rotate;
    private boolean animationFinished;
    // new
    private boolean firstRound = true;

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


    public void dealHandEvent(ActionEvent e){
        dealHandButton.setDisable(true);

        int firstCardDuration = 300;
        int delay = 100;
        oneCardAnimation(card1Place,back6,0,-340,500,firstCardDuration);
        oneCardAnimation(card2Place,back5,150,-340,500,firstCardDuration+delay);
        oneCardAnimation(card3Place,back4,2*150,-340,500,firstCardDuration +2*delay);
        oneCardAnimation(card4Place,back3,3*150,-340,500,firstCardDuration + 3*delay);
        oneCardAnimation(card5Place,back2,4*150,-340,500,firstCardDuration + 4*delay);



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

        //sequenced animation
        SequentialTransition seqTransition;
        if(!firstRound){
            seqTransition =
                    new SequentialTransition(rotateFrontCard,rotateBackCard,translate,
                            dealOutTranslate);

        } else {
            seqTransition = new SequentialTransition(dealOutTranslate);

        }
        seqTransition.play();
        seqTransition.setOnFinished((finish) -> {
            checkHandButton.setDisable(false);
        });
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

        firstRound = false;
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
        if(firstRound){
            seqTransition =
                    new SequentialTransition(rotateFrontCardFrom0
                            ,rotateBackCard,rotateFrontCardFrom90);
        } else {
            seqTransition = new SequentialTransition(rotateBackCard,rotateFrontCardFrom90);
        }
        seqTransition.play();

        seqTransition.setOnFinished((finish) -> {
            dealHandButton.setDisable(false);
        });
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

            frontCard.setVisible(true);
            rotateSingleCard(frontCard,duration,90);
            rotate.play();
            dealHandButton.setDisable(false);
        });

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



    // trash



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


    //animations



    private void rotateSingleCard(ImageView card,int durationMillis,int angle){
        rotate = new RotateTransition();
        rotate.setNode(card);
        rotate.setDuration(Duration.millis(durationMillis));
        rotate.setByAngle(angle);
        rotate.setAxis(Rotate.Y_AXIS);
    }














}