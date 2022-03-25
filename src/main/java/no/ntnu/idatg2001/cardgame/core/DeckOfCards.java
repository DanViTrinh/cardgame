package no.ntnu.idatg2001.cardgame.core;

import java.util.*;

/**
 * Represents a deck of 52 cards. Uses class PlayingCard as cards.
 *
 * @author Dan
 * @version 1.0
 */
public class DeckOfCards {
    private final char[] suit = {'S','H','D','C'};
    private List<PlayingCard> cards;
    Random random;

    /**
     * Creates an instance of DeckOfCards with 52 playing cars.
     */
    public DeckOfCards(){
        cards = new ArrayList<>();
        random = new Random();
        for(int i = 0; i < suit.length; i++){
            for(int j = 1; j < 14;j++){
                cards.add(new PlayingCard(suit[i],j));
            }
        }
    }

    //methods
    /**
     * Returns a random hand of cards.
     * Amount of cards returned are decided in param numberOfCards.
     *
     * @param numberOfCards the number of cards that will be returned.
     *                      numberOfCards must be non negative and less
     *                      than or equal to the deck size.
     * @return collection of random cards.
     * @throws IllegalArgumentException
     *         if numberOfCards is not 0<= numberOfCards <= 52.
     */
    public Collection<PlayingCard> dealHand(int numberOfCards)
            throws IllegalArgumentException{

        Collection<PlayingCard> randomHand = new ArrayList<>();

        if(numberOfCards > cards.size()){
            throw new IllegalArgumentException("The number of cards are more than " +
                    "the deck size.");
        } else if(numberOfCards <0){
            throw new IllegalArgumentException("Can not accept negative number of cards.");
        }

        for(int i = 0; i < numberOfCards;i++){
            int randomIndex =  random.nextInt(cards.size());
            randomHand.add(cards.get(randomIndex));
            cards.remove(randomIndex);
        }

        return randomHand;
    }


}
