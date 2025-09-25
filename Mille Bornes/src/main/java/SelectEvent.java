import java.awt.event.*;
import java.util.ArrayList;

// This is an event that will be called when a card is selected. (which corresponds to an index)

// This highlights possible moves

// The action command corresponds to the card index for the player hand + 1 (so its either 1, 2, 3, 4, 5, 6, 7)

// This ONLY does stuff when phase 2 is true and the others are false.
public class SelectEvent implements ActionListener {

  public void actionPerformed(ActionEvent e){
    int i = Integer.parseInt(e.getActionCommand()) - 1;    
    
    // System.out.println("Hand " + (i+1));

    if(Game.getPhase()==2){
      if(i==Game.getSelectedIndex()){
       Game.shiftPhase();
        Game.updateGame();
        // System.out.println("Move finalized!");
      }
      Game.setSelectedIndex(i);
      Game.updateGame();
    }
    

  }

}

