import java.util.ArrayList;
public class Player {
  /*
   * VARIABLES
   * 
   * The player has a hand, an arraylist of cards.
   * 
   * The player have drive + speed + safety piles, arraylists of cards
   * 
   * The player has 5 distance piles, each arraylists of cards.
   * 
   * The player has an int value, their mileage.
   * 
   */
  private ArrayList<Card> hand = new ArrayList<Card>();
  private ArrayList<Card> drive = new ArrayList<Card>();
  private ArrayList<Card> speed = new ArrayList<Card>();
  private ArrayList<Card> safety = new ArrayList<Card>();

  private ArrayList<Card> distance_25 = new ArrayList<Card>();
  private ArrayList<Card> distance_50 = new ArrayList<Card>();
  private ArrayList<Card> distance_75 = new ArrayList<Card>();
  private ArrayList<Card> distance_100 = new ArrayList<Card>();
  private ArrayList<Card> distance_200 = new ArrayList<Card>();

  private String name; 
  private int distanceTraveled;

  // Initializes the player. Draws a card 6 times. 
  Player(){
    for(int i = 0; i < 6; i++){
      this.drawCard(true);
    }

    // hand.add(new Card(Card.SAFETY, Card.DRIVE));
    // hand.add(new Card(Card.SAFETY, Card.GAS));
    // hand.add(new Card(Card.SAFETY, Card.TIRE));

    // Add a drive card
    Card D = new Card(Card.REMEDY, Card.DRIVE);
    this.drive.add(D);

    // Add a speed card
    Card S = new Card(Card.REMEDY, Card.SPEED);
    this.speed.add(S);
    
    distanceTraveled = 0;
  }

  /*
   * Method that will simulate drawing a card for a player. If draw is true, it
   * draws from the draw pile. If draw is false, it draws from the discard pile.
   * 
   * This will be something that is called in an event listener, depending on where the user clicks. 
   * A copy of the card is added to the deck. This is to avoid issues with directly referencing the deck array. 
   */
  public void drawCard(boolean draw){
    // Card C = Game.drawCard();
    if (draw){
      Card C = Game.drawCard();
      Card c = new Card(C.getType(), C.getSecondary());
      hand.add(c);
    }
    else {
      Card D = Game.drawDiscard();
      Card c = new Card (D.getType(), D.getSecondary());
      hand.add(c);
    } 
  }

  /*
   This is a function that takes a card from the user's hand and places it in a location.
  This is called in the game, on the player's object. It will never alter the enemy's hand directly.

  For instance, if player_1 decides to play a card on an enemy's hand, Game will call this method on player_2 rather than player_1, even though it isn't player_1's turn.
  */ 
  public void placeCard(int index, int location){
    Card c = hand.get(index);

    if(location == Game.DISCARD){
      Game.addDiscard(c);
      hand.remove(index);
    } else if(location == Game.PLAYER_DRIVE){
      drive.add(c);
      hand.remove(index);

    } else if(location == Game.PLAYER_SPEED){
      speed.add(c);
      hand.remove(index);

    } else if(location == Game.PLAYER_DISTANCE){
      if(c.getSecondary() == 25){
        distance_25.add(c);
        hand.remove(index);
        this.distanceTraveled += 25;

      } else if(c.getSecondary() == 50){
        distance_50.add(c);
        hand.remove(index);
        this.distanceTraveled += 50;

      } else if(c.getSecondary() == 75){
        distance_75.add(c);
        hand.remove(index);
        this.distanceTraveled += 75;

      } else if(c.getSecondary() == 100){
        distance_100.add(c);
        hand.remove(index);
        this.distanceTraveled += 100;

      } else if(c.getSecondary() == 200){
        distance_200.add(c);
        hand.remove(index);
        this.distanceTraveled += 200;
      }

    } else if(location == Game.PLAYER_SAFETY_DRIVE || location == Game.PLAYER_SAFETY_GAS || location == Game.PLAYER_SAFETY_TIRE || location == Game.PLAYER_SAFETY_ACCIDENT){
      
      safety.add(c);
      hand.remove(index);
    } 

  }


  // Adds a card to a location (only going to be speed or drive, this is called when the player plays a card on the enemy's piles --> discarding is handled in game)
  public void addCard(Card c, int location){
    if(location == Game.ENEMY_DRIVE){
      drive.add(c);
    } else if(location == Game.ENEMY_SPEED){
      speed.add(c);
    }
  }

  public void setName(String s){
    this.name = s;
  }
  
  /*
   * Getters
   */
  public String getName(){
    return name;
  }

  public ArrayList<Card> getHand() {
    return hand;
  }
  public ArrayList<Card> getDrive(){
    return drive;
  }
  public ArrayList<Card> getSpeed(){
    return speed;
  }

  public ArrayList<Card> getSafety(){
    return safety;
  }

  public ArrayList<Card> getDistance(int i){
    if(i == 25){
      return distance_25;
    } else if(i == 50){
      return distance_50;
    } else if(i == 75){
      return distance_75;
    } else if(i == 100){
      return distance_100;
    } else {
      return distance_200; 
    }
  }
  public int getDistanceTraveled(){
    // System.out.println("Distance: " + this.distanceTraveled);
    return this.distanceTraveled;

  }
}