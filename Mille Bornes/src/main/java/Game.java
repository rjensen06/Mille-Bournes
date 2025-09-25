import java.util.ArrayList;
import java.awt.*;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.imageio.ImageIO;

public class Game {
  // Locations
  public static final int DRAW = -11;
  public static final int PLAYER_HAND = -1;
  public static final int ENEMY_HAND = -2;
  public static final int DISCARD = -3;
  public static final int PLAYER_DRIVE = -4;
  public static final int ENEMY_DRIVE = -5;
  public static final int PLAYER_SPEED = -6;
  public static final int ENEMY_SPEED = -7;
  public static final int PLAYER_DISTANCE = -8;
  public static final int PLAYER_DISTANCE_25 = -80;
  public static final int PLAYER_DISTANCE_50 = -81;
  public static final int PLAYER_DISTANCE_75 = -82;
  public static final int PLAYER_DISTANCE_100 = -83;
  public static final int PLAYER_DISTANCE_200 = -84;
  public static final int PLAYER_SAFETY = -9;
  
  public static final int PLAYER_SAFETY_DRIVE = -91;
  public static final int PLAYER_SAFETY_GAS = -92;
  public static final int PLAYER_SAFETY_TIRE = -93;
  public static final int PLAYER_SAFETY_ACCIDENT = -94;

  // If this is true, it's player 1's turn, otherwise its player 2's turn
  public static boolean player = true;

  public static Player p1, p2;

  // Represents the different game "phases" when the game is being played. Explained futher down in detail in the gameLoop method (either 1, 2, or 3)
  private static int phase = 1;

  // Represents the current card selected. This is changed during phase 2 when the user chooses between cards, and is used in PlayEvent to actually place a card in the user's hand.
  private static int SELECTED_INDEX = -1;

  // A 106 card array that represents the deck in Milles Bourne. This is something
  // that will not change. When the draw method is called, a random index is
  // chosen and a card is returned.
  public static final Card[] deck = new Card[106];


  // --> The discard pile will be an arraylist that grows as cards are discarded.
  // Once this matches the draw pile, the discard pile will be cleared.
  public static ArrayList<Card> discard = new ArrayList<Card>();


  // Swing components
  static JFrame jframe;
  static TitlePanel title;
  static  RulesPanel rules;
  static PlayPanel play;
  static EndPanel end;

  //holds current panel
  static JPanel currentPanel;

  // Constructor that sets everything up
  Game() {
    // Initialize backend stuff
    this.initializeDeck();

    p1 = new Player();
    p2 = new Player();


    // Initialize swing stuff
    jframe = new JFrame("Mille Bournes");
    jframe.setLayout(null);
    jframe.setSize(700, 500);
    title = new TitlePanel();
    rules = new RulesPanel();
    play = new PlayPanel();
    end = new EndPanel(false, false);
    currentPanel = title;
    jframe.add(title);
    jframe.setVisible(true);
  }

  /*`
   * Initializes the deck.
   * 
   * There are 1 of each safety.
   * There are 5 stop, 4 speed limit, 3 out of gas, 3 flat tire, 3 accident
   * There are 14 drive, 6 end of limit, 6 gasoline, 6 spare tire, 6 repair,
   * There are 4 200 miles, 12 100 miles, 10 75 miles, 10 50 miles, 10 25 miles.
   */
  private void initializeDeck() {
    int index = 0;

    // 10 cards
    for (int i = index; i < 10; i++) {
      deck[i] = new Card(Card.DISTANCE, 25);

      index = i;
    }

    // 10 cards
    for (int i = index; i < 20; i++) {
      deck[i] = new Card(Card.DISTANCE, 50);

      index = i;
    }

    // 10 cards
    for (int i = index; i < 30; i++) {
      deck[i] = new Card(Card.DISTANCE, 75);

      index = i;
    }

    // 12 cards
    for (int i = index; i < 42; i++) {
      deck[i] = new Card(Card.DISTANCE, 100);

      index = i;
    }

    // 4 cards
    for (int i = index; i < 46; i++) {
      deck[i] = new Card(Card.DISTANCE, 200);

      index = i;
    }

    // 14 cards
    for (int i = index; i < 60; i++) {
      deck[i] = new Card(Card.REMEDY, Card.DRIVE);

      index = i;
    }

    // 6 cards
    for (int i = index; i < 66; i++) {
      deck[i] = new Card(Card.REMEDY, Card.SPEED);

      index = i;
    }

    // 6 cards
    for (int i = index; i < 72; i++) {
      deck[i] = new Card(Card.REMEDY, Card.GAS);

      index = i;
    }

    // 6 cards
    for (int i = index; i < 78; i++) {
      deck[i] = new Card(Card.REMEDY, Card.TIRE);

      index = i;
    }

    // 6 cards
    for (int i = index; i < 84; i++) {
      deck[i] = new Card(Card.REMEDY, Card.ACCIDENT);
      index = i;
    }

    // 5 cards
    for (int i = index; i < 89; i++) {
      deck[i] = new Card(Card.HAZARD, Card.DRIVE);

      index = i;
    }

    // 4 cards
    for (int i = index; i < 93; i++) {
      deck[i] = new Card(Card.HAZARD, Card.SPEED);

      index = i;
    }

    // 3 cards
    for (int i = index; i < 96; i++) {
      deck[i] = new Card(Card.HAZARD, Card.GAS);

      index = i;
    }

    // 3 cards
    for (int i = index; i < 99; i++) {
      deck[i] = new Card(Card.HAZARD, Card.TIRE);

      index = i;
    }

    // 3 cards
    for (int i = index; i < 102; i++) {
      deck[i] = new Card(Card.HAZARD, Card.ACCIDENT);

      index = i;
    }

    deck[102] = new Card(Card.SAFETY, Card.DRIVE);
    deck[103] = new Card(Card.SAFETY, Card.GAS);
    deck[104] = new Card(Card.SAFETY, Card.TIRE);
    deck[105] = new Card(Card.SAFETY, Card.ACCIDENT);

  }

  // returns size of discard array
  public static int DiscardSize(){
    return discard.size();
  }

  // Adds the card to the discard pile
  public static void addDiscard(Card c) {
    discard.add(c);
  }

  // Draws a card from the discard.
  public static Card drawDiscard() {
    Card c = discard.get(discard.size() - 1);

    discard.remove(discard.size() - 1);

    return c;
  }

  // Draws a card from the deck. If a safety is drawn, it is added to a list of
  // forbidden ints and will not ever be drawn again.
  public static Card drawCard() {
    int rand = (int) (Math.random() * deck.length);

    return deck[rand];
  }


  // Returns the possible moves associated with a card.
  public static ArrayList<Integer> possibleMoves(int index) {
    ArrayList<Integer> moves = new ArrayList<Integer>();

    ArrayList<Card> hand_one = (player) ? p1.getHand() : p2.getHand();
    ArrayList<Card> drive_one = (player) ? p1.getDrive() : p2.getDrive();
    ArrayList<Card> safety_one = (player) ? p1.getSafety() : p2.getSafety();

    ArrayList<Card> speed_one = (player) ? p1.getSpeed() : p2.getSpeed();
    ArrayList<Card> speed_two = (player) ? p2.getSpeed() : p1.getSpeed();
    ArrayList<Card> drive_two = (player) ? p2.getDrive() : p1.getDrive();
    ArrayList<Card> safety_two = (player) ? p2.getSafety() : p1.getSafety();

    Card selectedCard = hand_one.get(index);

      Card driveTopOne = drive_one.get(drive_one.size() - 1);
      Card driveTopTwo = drive_two.get(drive_two.size() - 1);


    Card speedTopTwo = null;
    Card speedTopOne = null;

    if(speed_two.size() > 0){
       speedTopTwo = speed_two.get(speed_two.size() - 1);
    } else speedTopTwo = new Card(Card.REMEDY, Card.SPEED);
    if(speed_one.size() > 0){
    speedTopOne = speed_one.get(speed_one.size() - 1);
    } else speedTopOne = new Card(Card.REMEDY, Card.SPEED);



    // Check distance possible moves
    if (selectedCard.getType() == Card.DISTANCE) {
      boolean safetyProtect = false;

      // Check if you have a safety that protects you.
      for(int i = 0; i < safety_one.size(); i++){
        Card s = safety_one.get(i);
        if(driveTopOne.getType() == Card.HAZARD){
          if(s.getSecondary() == Card.DRIVE){
            if(driveTopOne.getSecondary() == Card.DRIVE || driveTopOne.getSecondary() == Card.SPEED){
              // You have a drive/speed safety that protects you
              safetyProtect = true;
              // System.out.println("There was a matching card!");
              break;
            } 
            
          } else if(s.getSecondary() ==  driveTopOne.getSecondary()){
            // You have a safety that protects you
            // System.out.println("There was a matching card!");
            safetyProtect = true;
            break;
          }
        }
      }

      // You do not have a safety card that protects you
      if(!safetyProtect){
        // Is the top of your drive a stop? --> Can't play
        if (driveTopOne.getType() == Card.HAZARD) {
          moves.add(Game.DISCARD);
          // Is the top of your drive a speed limit? --> Only allow 50 or 25 miles
        } else if (speedTopOne.getType() == Card.HAZARD) {
          moves.add(Game.DISCARD);
          if (selectedCard.getSecondary() > 50) {
            moves.add(Game.DISCARD);
          } else if (selectedCard.getSecondary() == 25) {
            // moves.add(Game.PLAYER_DISTANCE);
            moves.add(Game.PLAYER_DISTANCE_25);
          } else if (selectedCard.getSecondary() == 50) {
            // moves.add(Game.PLAYER_DISTANCE);
            moves.add(Game.PLAYER_DISTANCE_50);
          }
        }

      }
      
      if(safetyProtect || (driveTopOne.getType() != Card.HAZARD && speedTopOne.getType() != Card.HAZARD)){
        moves.add(Game.DISCARD);
          int m = selectedCard.getSecondary();

          // They can play a move --> this is for the player class, while the others are
          // for the highlight possible moves method
          // moves.add(Game.PLAYER_DISTANCE);
        
          if (m == 25) {
            moves.add(Game.PLAYER_DISTANCE_25);
          } else if (m == 50) {
            moves.add(Game.PLAYER_DISTANCE_50);
          } else if (m == 75) {
            moves.add(Game.PLAYER_DISTANCE_75);
          } else if (m == 100) {
            moves.add(Game.PLAYER_DISTANCE_100);
          } else if (m == 200) {
            moves.add(Game.PLAYER_DISTANCE_200);
          }
      }
      // Check hazard possible moves
    } else if (selectedCard.getType() == Card.HAZARD) {
      // Do they have a matching safety card? Then you cannot play it
      int hazardType = selectedCard.getSecondary();
      boolean safetyBlocked = false;

      // Check through the enemy's safety cards --> If there is a safety, then you
      // cannot play this card
      for (Card c : safety_two) {
        if (c.getSecondary() == Card.DRIVE) {
          if (hazardType == Card.DRIVE || hazardType == Card.SPEED) {
            moves.add(Game.DISCARD);
            safetyBlocked = true;
            break;
          }
        } else {
          if (c.getSecondary() == hazardType) {
            moves.add(Game.DISCARD);
            safetyBlocked = true;
            break;
          }
        }
      }

      // If there is no safety
      if (!safetyBlocked) {
        // // Check the enemy's pile
        // Card e = driveTopTwo;
        // Card s = speedTopTwo;

        // Is it a speed limit card?
        if (selectedCard.getSecondary() == Card.SPEED) {
          // if (s.getType() == Card.HAZARD) {
          //   // Add it.
            moves.add(Game.ENEMY_SPEED);
            moves.add(Game.DISCARD);
          // }
        } else {
            // Add it
            moves.add(Game.ENEMY_DRIVE);
            moves.add(Game.DISCARD);
        }
      }

      // Check remedy possible moves
    } else if (selectedCard.getType() == Card.REMEDY) {
      int remedyType = selectedCard.getSecondary();
      boolean safetyBlocked2 = false;

      // Check your safety cards --> If there is a match, then you cannot play it and
      // must discard this
      for (Card c : safety_one) {
        if (c.getSecondary() == Card.DRIVE) {
          if (remedyType == Card.DRIVE || remedyType == Card.SPEED) {
            moves.add(Game.DISCARD);
            safetyBlocked2 = true;
            break;
          }
        } else {
          if (c.getSecondary() == remedyType) {
            moves.add(Game.DISCARD);
            safetyBlocked2 = true;
            break;
          }
        }
      }

      // If there isn't a safety on your pile
      if (!safetyBlocked2) {
        // Check your pile
        Card e = driveTopOne;
        Card s = speedTopOne;


        // Is it a speed limit card?
        if (selectedCard.getSecondary() == Card.SPEED) {
          if (s.getType() == Card.HAZARD) {
            // If there's a speed limit, add
            moves.add(Game.PLAYER_SPEED);
            moves.add(Game.DISCARD);
          } else {
            // If there is already an end of limit, discard it.
            moves.add(Game.DISCARD);
          }
        } else {
          if (e.getType() == Card.HAZARD && e.getSecondary() == selectedCard.getSecondary()) {
            // If there is a hazard, add
            moves.add(Game.DISCARD);
            moves.add(Game.PLAYER_DRIVE);
          } else {
            // If there isn't a hazard, discard
            moves.add(Game.DISCARD);
          }
        }
      }

      // Check safety possible moves
    } else if (selectedCard.getType() == Card.SAFETY) {
      boolean safetyDup = false;
      // You can always play a safety unless its a duplicate
      moves.add(Game.DISCARD);
      for(Card c : safety_one){
        if(c.getSecondary() == selectedCard.getSecondary()){
          safetyDup = true;
          break;
        }
      }

      // If there isn't a duplicate
      if(!safetyDup){
        // System.out.println("No dupes.");
        if(selectedCard.getSecondary() == Card.DRIVE){
          moves.add(Game.PLAYER_SAFETY_DRIVE);
        } else if(selectedCard.getSecondary() == Card.GAS){
          moves.add(Game.PLAYER_SAFETY_GAS);
        } else if(selectedCard.getSecondary() == Card.TIRE){
          moves.add(Game.PLAYER_SAFETY_TIRE);
        } else if(selectedCard.getSecondary() == Card.ACCIDENT){
          moves.add(Game.PLAYER_SAFETY_ACCIDENT);
        }
      }
    }
    return moves;
  }

  // Returns player 1 (if i is 1) else player 2 
  public Player getPlayer(int i){
    if(i == 1){
      return p1;
    } else return p2;
  }

  // Returns the current player
  public static Player getCurrentPlayer(){
    return (player) ? p1 : p2;
  }

  public int getCurrentPlayerNum(){
    if(getCurrentPlayer()==p1)
      return 1;
    else 
      return 2;
  }

  public static Player getOtherPlayer(){
    return (player) ? p2 : p1;
  }

  public int getOtherPlayerNum(){
    if(getOtherPlayer()==p1)
      return 1;
    else 
      return 2;
  }

  // Will place a card from a player's hand (the SELECTED_INDEX) depending on the player variable and the location
  public static void placeCard(int location){
    if(location== Game.ENEMY_DRIVE || location== Game.ENEMY_SPEED){
      
      // Make a card reference using the player's hand and selected index
      // Adds the card to the enemy's pile
      // Removes the card from the player's hand
      Card C = getCurrentPlayer().getHand().get(SELECTED_INDEX);
      getOtherPlayer().addCard(C,location);
      getCurrentPlayer().getHand().remove(SELECTED_INDEX);
    }
    else{
      getCurrentPlayer().placeCard(SELECTED_INDEX,location);
    }
  }

  // Will toggle the player turn (switching it)
  public static void turnSwitch(){
    player = !player;
  }

  // Switching between diff phases in game 
  public static void shiftPhase(){
    phase++;
    if(phase > 3){
      phase = 1;
    }
  }

  public static int getPhase(){
    return phase;
  }

  // Sets the selected card in the player's hand to this one (will always be 0-6)
  public static void setSelectedIndex(int i){
    SELECTED_INDEX = i;
  }

  public static int getSelectedIndex(){
    return SELECTED_INDEX;
  }

  // FRONT-END STUFF
  // Handles switching 
  public static void changePanel(int panelNum){
    //0 -> title
    //1 -> rules
    //2 -> play
    //3 -> end
    //4 -> off of rules

    if (panelNum != 4){
      jframe.remove(currentPanel);
      jframe.setVisible(false);
    }
    if (panelNum == 0) {
      jframe.add(title);
      currentPanel = title;
    } else if (panelNum == 1){
      jframe.add(rules);
    } else if (panelNum == 2){
      jframe.add(play);
      currentPanel = play;    
    } else if (panelNum == 3){
      // End screen stuff !
      jframe.add(end);
      currentPanel = end;
    } else if (panelNum == 4){
      jframe.remove(rules);
      jframe.setVisible(false);
      jframe.add(currentPanel);
    }
    jframe.setVisible(true);
  }

  
  // Turn algorithm
  /*
   * This method is the main loop of the game. It is a while loop that will always
   * be true until the game ends. It alternates between each turn and keeps track
   * of which player is currently playing. This method also handles all game -
   * user communication.
   * 
   * 
   * With event listeners, it will check user input and add a card. Game handles
   * the placing card as well, likely through event listeners. You could keep
   * track of a variable that sees if player 1 is playing or not (this changes
   * what player's placeCard method is called on)
   * 
   * GAME LOGIC -- Most of this will just be waiting, so use booleans for the diff phases
   * 
   * 1st phase --> Player is playing, nothing has been selected. They can either
   * click on the draw pile, or the discard pile.
   * 
   * 2nd phase --> Player draws a card from one of the decks depending on which
   * has been chosen, it is placed on their hand. When a user clicks on a card, moves are highlighted. These correspond to specific locations on the board. (this is another event listener, SelectEvent)
   * 
   * 3rd phase --> Player clicks on a move. The card is removed from their hand and placed at one of the locations (PlayEvent). The process now repeats.
   * 
   * NOTE: Another check is made after phase 4 that checks the distance if they won or not. 
   */

  // Handles the UI and switching between the different screens. This will paint all the cards in the proper areas for 
  public static void updateGame(){
    // System.out.println(player + ": " + phase);
    play.resetHighlights();

    // Get the hand variables and JButtons    
    ArrayList<Card> hand1 = (player) ? p1.getHand() : p2.getHand();
    
    JButton[] handButtons = play.getHandButtons();
    JButton[] blueButtons = play.getBlueButtons();
    JButton[] redButtons = play.getRedButtons();

    // Player piles
    ArrayList<Card> drive1 = (player) ? p1.getDrive() : p2.getDrive();
    ArrayList<Card> speed1 = (player) ? p1.getSpeed() : p2.getSpeed();
    ArrayList<Card> safety1 = (player) ? p1.getSafety() : p2.getSafety();
    ArrayList<Card> distance25 = (player) ? p1.getDistance(25) : p2.getDistance(25);
    ArrayList<Card> distance50 = (player) ? p1.getDistance(50) : p2.getDistance(50);
    ArrayList<Card> distance75 = (player) ? p1.getDistance(75) : p2.getDistance(75);
    ArrayList<Card> distance100 = (player) ? p1.getDistance(100) : p2.getDistance(100);
    ArrayList<Card> distance200 = (player) ? p1.getDistance(200) : p2.getDistance(200);

    // Enemy piles
    ArrayList<Card> drive2 = (player) ? p2.getDrive() : p1.getDrive();
    ArrayList<Card> speed2 = (player) ? p2.getSpeed() : p1.getSpeed();
    ArrayList<Card> safety2 = (player) ? p2.getSafety() : p1.getSafety();
    ArrayList<Card> distance25_2 = (player) ? p2.getDistance(25) : p1.getDistance(25);
    ArrayList<Card> distance50_2 = (player) ? p2.getDistance(50) : p1.getDistance(50);
    ArrayList<Card> distance75_2 = (player) ? p2.getDistance(75) : p1.getDistance(75);
    ArrayList<Card> distance100_2 = (player) ? p2.getDistance(100) : p1.getDistance(100);
    ArrayList<Card> distance200_2 = (player) ? p2.getDistance(200) : p1.getDistance(200);

    // Reset safety piles
      for(int i = 0; i < 4; i++){
        blueButtons[i].setIcon(null);
      }

      for(int i = 0; i < 4; i++){
        int j = i + 7;
        redButtons[j].setIcon(null);
      }

    

    
    // Draws the current player's hand
    for(int i = 0; i < handButtons.length; i++){
      if(i + 1 > hand1.size()){
        handButtons[i].setIcon(null);
      }else{
        Card c = hand1.get(i);
        handButtons[i].setIcon(c.getImage());
      } 
    }

    // Draw the player piles
    if(drive1.size() > 0){
      Card c = drive1.get(drive1.size() - 1);
      blueButtons[4].setIcon(c.getImage());
    } 
    if(speed1.size() > 0){
      Card c = speed1.get(speed1.size() - 1);
      blueButtons[5].setIcon(c.getImage());
    } else blueButtons[5].setIcon(null);

    
    if(safety1.size() > 0){
      for(int i = 0; i < safety1.size(); i++){
        Card c = safety1.get(i);
        int j = i;
        if(c.getSecondary() == Card.DRIVE){
          j = 0;
        } else if(c.getSecondary() == Card.GAS){
          j = 1;
        } else if(c.getSecondary() == Card.TIRE){
          j = 2;
        } else if(c.getSecondary() == Card.ACCIDENT){
          j = 3;
        }
        blueButtons[j].setIcon(c.getImage());
      }
    }


    if(safety2.size() > 0){
      for(int i = 0; i < safety2.size(); i++){
        Card c = safety2.get(i);
        int j = i;
        if(c.getSecondary() == Card.DRIVE){
          j = 10;
        } else if(c.getSecondary() == Card.GAS){
          j = 9;
        } else if(c.getSecondary() == Card.TIRE){
          j = 8;
        } else if(c.getSecondary() == Card.ACCIDENT){
          j = 7;
        }
        redButtons[j].setIcon(c.getImage());
      }
    }


    // Draw player distance. Depending on the amount of distance cards, draw text underneath the cards, like x2 if they have two of the same card. 
    if(distance25.size() > 0){
      Card c = new Card(Card.DISTANCE, 25);
      blueButtons[6].setIcon(c.getImage());
    } else blueButtons[6].setIcon(null);
    if(distance50.size() > 0){
      Card c = new Card(Card.DISTANCE, 50);
      blueButtons[7].setIcon(c.getImage());
    } else blueButtons[7].setIcon(null);
    if(distance75.size()>0){
      Card c = new Card(Card.DISTANCE, 75);
      blueButtons[8].setIcon(c.getImage());
    }else blueButtons[8].setIcon(null);
    if(distance100.size()>0){
      Card c = new Card(Card.DISTANCE, 100);
      blueButtons[9].setIcon(c.getImage());
    } else blueButtons[9].setIcon(null);
    if(distance200.size() > 0){
      Card c = new Card(Card.DISTANCE, 200);
      blueButtons[10].setIcon(c.getImage());
    } else blueButtons[10].setIcon(null);

    // Draw the enemy piles
    if(drive2.size() > 0){
      Card c = drive2.get(drive2.size() - 1);
      redButtons[6].setIcon(c.getImage());
    } 
    if(speed2.size() > 0){
      Card c = speed2.get(speed2.size() - 1);
      redButtons[5].setIcon(c.getImage());
    } else redButtons[5].setIcon(null);

    // Draw the enemy distance piles
    if(distance25_2.size() > 0){
      Card c = new Card(Card.DISTANCE, 25);
      redButtons[4].setIcon(c.getImage());
    }else redButtons[4].setIcon(null);
    if(distance50_2.size() > 0){
      Card c = new Card(Card.DISTANCE, 50);
      redButtons[3].setIcon(c.getImage());
    } else redButtons[3].setIcon(null);
    if(distance75_2.size()>0){
      Card c = new Card(Card.DISTANCE, 75);
      redButtons[2].setIcon(c.getImage());
    } else redButtons[2].setIcon(null);
    if(distance100_2.size()>0){
      Card c = new Card(Card.DISTANCE, 100);
      redButtons[1].setIcon(c.getImage());
    } else redButtons[1].setIcon(null);
    if(distance200_2.size() > 0){
      Card c = new Card(Card.DISTANCE, 200);
      redButtons[0].setIcon(c.getImage());
    } else redButtons[0].setIcon(null);

    // Draw discard
    if(discard.size() > 0){
      Card c = discard.get(discard.size() - 1);
      play.getDiscard().setIcon(c.getImage());
    } else play.getDiscard().setIcon(null);


    // Yellow highlights
    if(phase == 2){
      if(SELECTED_INDEX >= 0){
        ArrayList<Integer> locations = possibleMoves(SELECTED_INDEX);
        // System.out.println("Selected Card: " + getCurrentPlayer().getHand().get(SELECTED_INDEX));
        // for(int i : locations){
          // System.out.println("Location: " + i);
        // }
        play.highlightLocations(locations, 2, SELECTED_INDEX);

      }
      
      // Green highlights
    } else if(phase == 3){
      if(SELECTED_INDEX >= 0){
        ArrayList<Integer> locations = possibleMoves(SELECTED_INDEX);
        play.highlightLocations(locations, 3, SELECTED_INDEX);
      }
    }

    // Set all the points
    play.p1Points.setText(p1.getName() + ": " + p1.getDistanceTraveled());
    play.p2Points.setText(p2.getName() + ": " + p2.getDistanceTraveled());

    // updates top mile amount Labels
    if (distance200_2.size() < 2){
      play.topMileAmountLabels[0].setText("");
    } else {
      play.topMileAmountLabels[0].setText("x" + distance200_2.size());
    }
    if (distance100_2.size() < 2){
      play.topMileAmountLabels[1].setText("");
    } else {
      play.topMileAmountLabels[1].setText("x" + distance100_2.size());
    }
    if (distance75_2.size() < 2){
      play.topMileAmountLabels[2].setText("");
    } else {
      play.topMileAmountLabels[2].setText("x" + distance75_2.size());
    }
    if (distance50_2.size() < 2){
      play.topMileAmountLabels[3].setText("");
    } else {
      play.topMileAmountLabels[3].setText("x" + distance50_2.size());
    }
    if (distance25_2.size() < 2){
      play.topMileAmountLabels[4].setText("");
    } else {
      play.topMileAmountLabels[4].setText("x" + distance25_2.size());
    }

    // updates bottom mile amount Labels
    if (distance25.size() < 2){
      play.bottomMileAmountLabels[0].setText("");
    } else {
      play.bottomMileAmountLabels[0].setText("x" + distance25.size());
    }
    if (distance50.size() < 2){
      play.bottomMileAmountLabels[1].setText("");
    } else {
      play.bottomMileAmountLabels[1].setText("x" + distance50.size());
    }
    if (distance75.size() < 2){
      play.bottomMileAmountLabels[2].setText("");
    } else {
      play.bottomMileAmountLabels[2].setText("x" + distance75.size());
    }
    if (distance100.size() < 2){
      play.bottomMileAmountLabels[3].setText("");
    } else {
      play.bottomMileAmountLabels[3].setText("x" + distance100.size());
    }
    if (distance200.size() < 2){
      play.bottomMileAmountLabels[4].setText("");
    } else {
      play.bottomMileAmountLabels[4].setText("x" + distance200.size());
    }
    
    
    // End condition. This should change what the end screen is
    if(p1.getDistanceTraveled() >= 1000){
      end.winnerName(p1.getName());
      changePanel(3);
    } else if(p2.getDistanceTraveled() >= 1000){
      end.winnerName(p2.getName());
      changePanel(3);
    }
  }

  
  public static void clearGame(){
    // clear static variables
    player = true;
    phase = 1; 
    SELECTED_INDEX = -1;
    discard.clear();

    // Re-initializes the player
    p1 = new Player();
    p2 = new Player();
  }

}
