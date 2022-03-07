package no.ntnu.idatg2001.cardgame.core;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HandOfCardsTest {
    HandOfCards hand;

    @BeforeEach
    void init(){
        hand = new HandOfCards(5);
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
}