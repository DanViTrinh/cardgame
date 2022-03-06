package no.ntnu.idatg2001.cardgame.core;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

class DeckOfCardsTest {
    DeckOfCards deckOfCards;

    @BeforeEach
    void init(){
        deckOfCards = new DeckOfCards();
    }

    @Test
    /**
     * Negative test + positive tests
     * sorts hand to see if the hand is equal to the
     * expected hand.
     */
    void dealHandTest(){
        try{
            deckOfCards.dealHand(-1);
            fail();
        } catch (IllegalArgumentException e){
            assertTrue(true);
        }

        try{
            deckOfCards.dealHand(99);
            fail();
        } catch (IllegalArgumentException e){
            assertTrue(true);
        }


        Collection<PlayingCard> randomFullHand =
                deckOfCards.dealHand(52);
        assertEquals(52,randomFullHand.size());

        // sorting random hand to ease testing
        List<PlayingCard> sortedHand = randomFullHand
                .stream().sorted(Comparator.comparingInt(PlayingCard::getFace))
                .sorted(Comparator.comparing(PlayingCard::getSuit))
                .collect(Collectors.toList());

        List<PlayingCard> expectedHand = new ArrayList<>();

        char[] suit = {'C','D','H','S'};

        for(int i =0; i< suit.length; i++){
            for(int j = 1; j< 14;j++){
                expectedHand.add(new PlayingCard(suit[i],j));
            }
        }

        int index = 51;

        while(index >= 0){
            assertEquals(expectedHand.get(index).getAsString()
            ,sortedHand.get(index).getAsString());
            index--;
        }

        //remove "//" to see the sorted hand
        //sortedHand.forEach(card -> System.out.println(card.getAsString()));

    }







}