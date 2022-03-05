package no.ntnu.idatg2001.cardgame.core;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PlayingCardTest {
    PlayingCard playingCard;

    @BeforeEach
    void init(){
        playingCard = new PlayingCard('S',1);
    }

    @Test
    void getAsString() {
        String expected = "S1";
        assertEquals(expected, playingCard.getAsString());
    }

    @Test
    void getSuit() {
        assertEquals('S', playingCard.getSuit());
    }

    @Test
    void getFace() {
        assertEquals(1,playingCard.getFace());
    }
}