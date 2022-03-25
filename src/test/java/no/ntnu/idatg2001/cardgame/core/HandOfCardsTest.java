package no.ntnu.idatg2001.cardgame.core;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class HandOfCardsTest {
    HandOfCards hand;
    HandOfCards fullhand;

    @BeforeEach
    void init(){
        hand = new HandOfCards(5);
        fullhand = new HandOfCards(52);
    }

    @Test
    void wrongNumberOfCards(){
        HandOfCards wrongHand = null;
        try{
            wrongHand = new HandOfCards(-5);
            fail();
        } catch (IllegalArgumentException e){
            assertTrue(true);
        }
        assertNull(wrongHand);

        try{
            wrongHand = new HandOfCards(66);
            fail();
        } catch (IllegalArgumentException e){
            assertTrue(true);
        }

        assertNull(wrongHand);

    }



    @Test
    void checkFor5cardFlush() {
        HandOfCards wrongHand = new HandOfCards(2);
        try{
            wrongHand.checkFor5cardFlush();
            fail();
        } catch (IllegalArgumentException e ){
            assertTrue(true);
        }

        HandOfCards winningHand = new HandOfCards(52);
        try{

            assertTrue(winningHand.checkFor5cardFlush());
        } catch (NullPointerException e){
            fail();
        }
    }

    @Test
    void getSumOfFaces(){
        int sumOfFaces = fullhand.getSumOfFaces();
        assertEquals(364,sumOfFaces);
    }


    @Test
    void getAllHearts(){
        List<PlayingCard> allHearts = fullhand.getAllHearts();
        allHearts
                .forEach(card ->
                        assertEquals('H',card.getSuit()));
        assertEquals(13,allHearts.size());
    }

    @Test
    void checkQueenOfSpades(){
        assertEquals(true,fullhand.checkQueenOfSpades());
        try{
            HandOfCards emptyHand = new HandOfCards(0);
            assertEquals(false,emptyHand.checkQueenOfSpades());
        } catch (IllegalArgumentException e){
            fail();
        }
    }

}