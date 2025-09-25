import java.awt.event.*;
import java.util.ArrayList;

// This class handles when a user plays a card. It checks the game phase to see if it is the right time to play (on the discard). It checks the player turn. Then, it sees if the move is valid. After this check succeeds, it places the card on the board, which will call a Game method to place a card on a player's hand.

// The action command corresponds to a game location (variables in the Game Class)
public class PlayEvent implements ActionListener{

  public void actionPerformed(ActionEvent e){
    // Is phase 3 true? If so, then the rest of the method runs. Otherwise it doesn't 
    int L = Integer.parseInt(e.getActionCommand());

    // System.out.println("Location " + L);
    if(Game.getPhase()==3) {
      // Check each of the possible moves to make sure the move is valid. If it is, then place the card on the pile. Their turn is over.
        for(Integer c: Game.possibleMoves(Game.getSelectedIndex())){
          // System.out.println(c);
          if(c == L){
            // If this is a distance card, then it will have the int of Game.PLAYER_DISTANCE_# rather than the expected Game.PLAYER_DISTANCE --> Add a check to make sure this is fixed 

            if(L == Game.PLAYER_DISTANCE_25 || L == Game.PLAYER_DISTANCE_50 || L == Game.PLAYER_DISTANCE_75 || L == Game.PLAYER_DISTANCE_100 || L == Game.PLAYER_DISTANCE_200){
              Game.placeCard(Game.PLAYER_DISTANCE);
            } else{
               Game.placeCard(L);
            }
           

            // Phase 3 --> Phase 1
            Game.shiftPhase();

            // If it's a safety card, their turn does not end.
            if(!(L == Game.PLAYER_SAFETY_DRIVE || L == Game.PLAYER_SAFETY_GAS || L == Game.PLAYER_SAFETY_TIRE || L == Game.PLAYER_SAFETY_ACCIDENT)){
              // The player's turn is now over
              Game.turnSwitch();
            } 

            // Update screen
            Game.updateGame();

            Game.setSelectedIndex(-1);

            break;
          }
        }

    }
  }
}