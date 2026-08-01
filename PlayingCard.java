/*
Object oriented programming Lab 6 question 4

Complete the PlayingCard class below by
1.	declaring the enum Suit with values in order: HEARTS, DIAMONDS, CLUBS, SPADES
2.	declaring the enum Rank with values in order: Ace, Two, Three, Four, Five, Six, Seven, Eight, Nine, Ten, Jack, Queen, King
3.	Declaring instance variable suit of type Suit
4.	Declaring instance variable rank of type Rank
5.	Writing the constructor method to initialise suit and rank with input parameters
6.	Overring String toString() to return a String of the form this.rank+" of "+this.suit
7.	Writing the static public PlayingCard[] standardDeck() which returns an array of 52 PlayingCard objects, in the ordering specified by the enums
For example:
Test	Result
PlayingCard[] deck = PlayingCard.standardDeck();
for(int i = 0;i<4;i++)
{
    System.out.println(deck[i]);
}	Ace of HEARTS
Two of HEARTS
Three of HEARTS
Four of HEARTS

PlayingCard.main(new String[]{});	Ace of HEARTS
King of SPADES






        

Starter code

public class PlayingCard 
{
	
	//delcare Suit enum here
	
	//declare Rank enum here
	
	
	//instance variables go here

    //constructor goes here
	
	//toString goes here
	
	
	//complete this method
	static public PlayingCard[] standardDeck()
	{
		
		return null;
	}
	
	
	//main method to test your code.
	public static void main(String[] args)
	{
		PlayingCard[] deck = PlayingCard.standardDeck();
		System.out.println(deck[0]);
		System.out.println(deck[51]);
		
	}
}
*/
public class PlayingCard
{
    // 1. Declare Suit enum here
    public enum Suit {
        HEARTS, DIAMONDS, CLUBS, SPADES
    }
    
    // 2. Declare Rank enum here
    public enum Rank {
        Ace, Two, Three, Four, Five, Six, Seven, Eight, Nine, Ten, Jack, Queen, King
    }
    
    // 3 & 4. Instance variables go here
    private Suit suit;
    private Rank rank;
    
    // 5. Constructor goes here
    public PlayingCard(Suit suit, Rank rank) {
        this.suit = suit;
        this.rank = rank;
    }
    
    // 6. toString goes here
    @Override
    public String toString() {
        return this.rank + " of " + this.suit;
    }
    
    // 7. Complete this method
    static public PlayingCard[] standardDeck() {
        PlayingCard[] deck = new PlayingCard[52];
        int cardIndex = 0;
        
        // Create all 52 cards following the ordering specified by the enums
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                deck[cardIndex] = new PlayingCard(suit, rank);
                cardIndex++;
            }
        }
        
        return deck;
    }
    
    // Main method to test your code
    public static void main(String[] args) {
        PlayingCard[] deck = PlayingCard.standardDeck();
        System.out.println(deck[0]);
        System.out.println(deck[51]);
    }
}
