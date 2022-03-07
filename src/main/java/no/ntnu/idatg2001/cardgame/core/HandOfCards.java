package no.ntnu.idatg2001.cardgame.core;


import java.util.Collection;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Represents a hand of random cards. The amount of cards has to be stated.
 *
 * @author Dan
 * @version 1.0
 */
public class HandOfCards {
    Collection<PlayingCard> cards;
    DeckOfCards deckOfCards;

    /**
     * Initialises hand of card with random cards.
     * The amount has to be specified in the param.
     * @param numberOfCards number of cards in the hand.
     * @throws IllegalArgumentException
     *         if numberOfCards is not 0<= numberOfCards <= 52.
     */
    public HandOfCards(int numberOfCards) throws IllegalArgumentException{
        deckOfCards = new DeckOfCards();
        cards = deckOfCards.dealHand(numberOfCards);

    }

    // methods
    /**
     * Checks if there is a 5 card flush from a hand larger or equal to 5.
     * @return boolean of whether there is a flush or not.
     * @throws IllegalArgumentException if hand is less than 5
     * @throws NullPointerException if something wrong has been written in the code
     *         this should never be thrown unless there has been a mistake in this
     *         method.
     */
    public boolean checkFor5cardFlush() throws IllegalArgumentException, NullPointerException{
        if(cards.size() < 5){
            throw new IllegalArgumentException(
                    "Has to have 5 or more cards in hand to " +
                            "check for flush");
        }
        Optional<Long> bestResult = cards.stream()
                .collect(Collectors
                        .groupingBy(PlayingCard::getSuit, Collectors.counting()))
                .values().stream().max(Long::compare);

        if(bestResult.isEmpty()){
            throw new NullPointerException("Error this shouldn't happen");
        }

        return bestResult.get() >= 5;
    }





}
