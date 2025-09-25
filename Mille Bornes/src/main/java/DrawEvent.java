import java.awt.event.*;

// This is an event that will draw a card from the draw pile OR discard pile depending on what button was clicked.

// draw button --> action command of Game.DRAW
// discard button --> action command of Game.DISCARD

// This also should have another check to see if the discard is empty or not (meaning you can't draw from there, so nothing happens)

// This will place a card in the user's hand with drawCard() or drawDiscard()

// Because the user can place a card in the discard, there needs to be a check to which phase it currently is. If it is phase 1, then it behaves as explained above. Otherwise, it behaves like SelectEvent, removing the card
public class DrawEvent implements ActionListener {

  private boolean isEmpty(){
    if (Game.DiscardSize()==0)
      return true;
    else
      return false;
  }


  public void actionPerformed(ActionEvent e){
    int p = Integer.parseInt(e.getActionCommand());
// System.out.println("Draw " + p);
    
    // The following is only when phase 1 is true --> SHIFT PHASE AFTER THIS IS DONE
    if(Game.getPhase()==1){
      if(p==Game.DISCARD){
        if(!isEmpty()){
          Game.getCurrentPlayer().drawCard(false);
          Game.shiftPhase();
          Game.updateGame();
        }
      } else if(p==Game.DRAW){
          Game.getCurrentPlayer().drawCard(true);
        Game.shiftPhase();
        Game.updateGame();
      }
      
    } else if(Game.getPhase() == 3){
      for(Integer c: Game.possibleMoves(Game.getSelectedIndex())){
        if(c==Game.DISCARD){
          Game.placeCard(Game.DISCARD);
          Game.shiftPhase();
          Game.setSelectedIndex(-1);
          Game.turnSwitch();
          Game.updateGame();
  
          break;
        }      
      }
    }

    

  }


}

