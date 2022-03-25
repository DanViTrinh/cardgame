package no.ntnu.idatg2001.cardgame.core;


import java.util.Collection;
import java.util.List;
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

    // getters
    public Collection<PlayingCard> getCards(){
        return cards;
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

    /**
     * Calculates and returns the total score of all the faces
     * in the hand.
     * @return sum of all faces in hand.
     */
    public int getSumOfFaces(){
        return Math.toIntExact(
                cards.stream().map(PlayingCard::getFace)
                        .reduce(0,(face1,face2) -> face1 + face2));
    }

    // https://stackoverflow.com/questions/21522341/collection-to-stream-to-a-new-collection
    /**
     * Gets all hearts in the hand in a list and returns the list.
     * @return list of all hearts in the hand.
     */
    public List<PlayingCard> getAllHearts(){
        return cards.stream()
                .filter(p -> p.getSuit() == 'H')
                .toList();
    }

    /**
     * Checks for a queen of spades in the hand.
     * If queen of spades is found true is returned.
     * Otherwise, false.
     * @return whether queen of spades is in the deck.
     */
    public boolean checkQueenOfSpades(){
        return cards.stream()
                .filter(c -> c.getSuit() == 'S')
                .filter(ca -> ca.getFace() == 12)
                .count() == 1;
    }

}
