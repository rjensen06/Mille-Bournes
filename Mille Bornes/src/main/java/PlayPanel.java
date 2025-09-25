import java.awt.*;
import javax.swing.*;
import javax.swing.border.Border;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

class PlayPanel extends JPanel implements ActionListener{

  JLabel mileCardLabel;

  private DrawEvent drawEvent = new DrawEvent();
  private SelectEvent selectEvent = new SelectEvent();
  private PlayEvent playEvent = new PlayEvent();
  private final Color CARD_AMOUNT_RED = Color.decode("#9f2d12");
  private final Color CARD_AMOUNT_BLUE = new Color(15, 15, 132);
  
  JButton[] redCardLabels = new JButton[11];
  JButton[] drawCardLabels = new JButton[2];
  JButton[] blueCardLabels = new JButton[11];
  JButton[] handCardLabels = new JButton[7];
  JButton toRules;

  JLabel p1Points = new JLabel("player1: 0");
  JLabel p2Points = new JLabel("player2: 0");
  
  //red screen labels
  JLabel topMileLabels = new JLabel("200       100        75         50        25");
  JLabel topPileLabels = new JLabel("Speed    Drive                              Safety Cards");
  JLabel bottomMileLabels = new JLabel("25        50        75        100       200");
  JLabel bottomPileLabels = new JLabel("Safety Cards                                 Drive    Speed");

  JLabel[] topMileAmountLabels = new JLabel[5];
  JLabel[] bottomMileAmountLabels = new JLabel[5];


  Border redLine = BorderFactory.createLineBorder(Color.red);
  Border blackLine = BorderFactory.createLineBorder(Color.black);
  Border blueLine = BorderFactory.createLineBorder(Color.decode("#000099"));
  Border yellowLine = BorderFactory.createLineBorder(Color.yellow);
  Border greenLine = BorderFactory.createLineBorder(Color.green);

  public void paintComponent(Graphics g) {
    super.paintComponent(g);
    g.setColor(Color.BLACK);
    g.drawRect(3, 3, 694, 394);
    g.drawLine(3, 310, 697, 310);
    g.drawLine(170, 310, 170, 397);
    g.drawString("  Draw   Discard", 300, 190);
    g.drawString("Rules", 640, 345);
  }

  public PlayPanel(){
    setSize(700, 400);
    setLayout(null);

    ImageIcon backOfCard = new ImageIcon("Images/back.png");
    Image backOfCardImage = backOfCard.getImage();
    backOfCardImage = backOfCardImage.getScaledInstance(40, 50, java.awt.Image.SCALE_SMOOTH);
    backOfCard = new ImageIcon(backOfCardImage);

    ImageIcon rulesIcon = new ImageIcon("Images/Rules.png");
    Image rulesImage = rulesIcon.getImage();
    rulesImage = rulesImage.getScaledInstance(40, 40, java.awt.Image.SCALE_SMOOTH);
    rulesIcon = new ImageIcon(rulesImage);

    for (int i=0; i<11; i++){
      redCardLabels[i] = new JButton();
      redCardLabels[i].setBorder(redLine);
    }

    redCardLabels[0].setBounds(20, 10, 40, 50);
    redCardLabels[1].setBounds(70, 10, 40, 50);
    redCardLabels[2].setBounds(120, 10, 40, 50);
    redCardLabels[3].setBounds(170, 10, 40, 50);
    redCardLabels[4].setBounds(220, 10, 40, 50);
    
    redCardLabels[5].setBounds(330, 10, 40, 50);
    redCardLabels[6].setBounds(380, 10, 40, 50);

    
    redCardLabels[7].setBounds(490, 10, 40, 50);
    redCardLabels[8].setBounds(540, 10, 40, 50);
    redCardLabels[9].setBounds(590, 10, 40, 50);
    redCardLabels[10].setBounds(640, 10, 40, 50);

    for (int i=0; i<11; i++){
      add(redCardLabels[i]);

      if(i == 5){
        // Speed Card
        redCardLabels[i].setActionCommand(Game.ENEMY_SPEED + "");
        redCardLabels[i].addActionListener(playEvent);
        
      } else if(i == 6){
        // Drive Card
        redCardLabels[i].setActionCommand(Game.ENEMY_DRIVE + "");
        redCardLabels[i].addActionListener(playEvent);
      }
    }

    drawCardLabels[0] = new JButton(backOfCard);
    drawCardLabels[1] = new JButton();
    drawCardLabels[0].setBorder(blackLine);
    drawCardLabels[1].setBorder(blackLine);
    drawCardLabels[0].setBounds(305, 125, 40, 50);
    drawCardLabels[1].setBounds(355, 125, 40, 50);
    add(drawCardLabels[0]);
    add(drawCardLabels[1]);

    // Draw Card
    drawCardLabels[0].setActionCommand(Game.DRAW + "");
    drawCardLabels[0].addActionListener(drawEvent);

    // Discard card
    drawCardLabels[1].setActionCommand(Game.DISCARD + "");
    drawCardLabels[1].addActionListener(drawEvent);

    for (int i=0; i<11; i++){
      blueCardLabels[i] = new JButton();
      blueCardLabels[i].setBorder(blueLine);
    }
    blueCardLabels[0].setBounds(20, 250, 40, 50);
    blueCardLabels[1].setBounds(70, 250, 40, 50);
    blueCardLabels[2].setBounds(120, 250, 40, 50);
    blueCardLabels[3].setBounds(170, 250, 40, 50);
    blueCardLabels[4].setBounds(280, 250, 40, 50);
    blueCardLabels[5].setBounds(330, 250, 40, 50);
    blueCardLabels[6].setBounds(440, 250, 40, 50);
    blueCardLabels[7].setBounds(490, 250, 40, 50);
    blueCardLabels[8].setBounds(540, 250, 40, 50);
    blueCardLabels[9].setBounds(590, 250, 40, 50);
    blueCardLabels[10].setBounds(640, 250, 40, 50);
    
    for (int i=0; i<11; i++){
      add(blueCardLabels[i]);
      if(i <= 3){
        if(i == 0){
          blueCardLabels[i].setActionCommand(Game.PLAYER_SAFETY_DRIVE + "");
        } else if(i == 1){
          blueCardLabels[i].setActionCommand(Game.PLAYER_SAFETY_GAS + "");
        } else if(i == 2){
          blueCardLabels[i].setActionCommand(Game.PLAYER_SAFETY_TIRE + "");
        } else if(i == 3){
          blueCardLabels[i].setActionCommand(Game.PLAYER_SAFETY_ACCIDENT + "");
        }
        // Player safety cards
        blueCardLabels[i].addActionListener(playEvent);
      } else if(i == 4){
        // Player drive
        blueCardLabels[i].setActionCommand(Game.PLAYER_DRIVE + "");
        blueCardLabels[i].addActionListener(playEvent);
      } else if(i == 5){
        // Player speed
        blueCardLabels[i].setActionCommand(Game.PLAYER_SPEED + "");
        blueCardLabels[i].addActionListener(playEvent);
        
      } else if(i >= 6){
        // Player distance
        if(i == 6){
          blueCardLabels[i].setActionCommand(Game.PLAYER_DISTANCE_25 + "");
        } else if(i == 7){
          blueCardLabels[i].setActionCommand(Game.PLAYER_DISTANCE_50 + "");
        } else if(i == 8){
          blueCardLabels[i].setActionCommand(Game.PLAYER_DISTANCE_75 + "");
        } else if(i == 9){
          blueCardLabels[i].setActionCommand(Game.PLAYER_DISTANCE_100 + "");
        } else if(i == 10){
          blueCardLabels[i].setActionCommand(Game.PLAYER_DISTANCE_200 + "");
        }

        blueCardLabels[i].addActionListener(playEvent);
      }
    }

    for (int i=0; i<7; i++){
      handCardLabels[i] = new JButton();
      handCardLabels[i].setBorder(blueLine);
    }
    handCardLabels[0].setBounds(200, 330, 40, 50);
    handCardLabels[1].setBounds(260, 330, 40, 50);
    handCardLabels[2].setBounds(320, 330, 40, 50);
    handCardLabels[3].setBounds(380, 330, 40, 50);
    handCardLabels[4].setBounds(440, 330, 40, 50);
    handCardLabels[5].setBounds(500, 330, 40, 50);
    handCardLabels[6].setBounds(560, 330, 40, 50);
    
    for (int i=0; i<7; i++){
      add(handCardLabels[i]);
      handCardLabels[i].setActionCommand((i + 1) + "");
      handCardLabels[i].addActionListener(selectEvent);
    }

    toRules = new JButton(rulesIcon);
    toRules.setBounds(640, 350, 40, 40);
    toRules.addActionListener(this);
    toRules.setActionCommand("toRules");
    add(toRules);

    p1Points.setBounds(10, 330, 150, 20);
    p1Points.setFont(new Font("Ariel", Font.PLAIN, 12));
p1Points.setForeground(Color.BLUE);
    add(p1Points);
    p2Points.setBounds(10, 335, 150, 70);
    p2Points.setFont(new Font("Ariel", Font.PLAIN, 12));
p2Points.setForeground(Color.RED);
    add(p2Points);

    topMileLabels.setBounds(25, 65, 500, 20);
    topMileLabels.setForeground(Color.RED);
    add(topMileLabels);
    topPileLabels.setBounds(330, 65, 500, 20);
    topPileLabels.setForeground(Color.RED);
    topPileLabels.setFont(new Font("Ariel", Font.PLAIN, 12));
    add(topPileLabels);
    bottomMileLabels.setBounds(450, 225, 500, 20);
    bottomMileLabels.setForeground(Color.BLUE);
    add(bottomMileLabels);
    bottomPileLabels.setBounds(70, 225, 500, 20);
    bottomPileLabels.setForeground(Color.BLUE);
    bottomPileLabels.setFont(new Font("Ariel", Font.PLAIN, 12));
    add(bottomPileLabels);

    for (int i=0; i<5; i++){
      topMileAmountLabels[i] = new JLabel("");
      bottomMileAmountLabels[i] = new JLabel("");
    }
    
    topMileAmountLabels[0].setBounds(30, 80, 50, 20);
    topMileAmountLabels[1].setBounds(80, 80, 50, 20);
    topMileAmountLabels[2].setBounds(133, 80, 50, 20);
    topMileAmountLabels[3].setBounds(185, 80, 50, 20);
    topMileAmountLabels[4].setBounds(233, 80, 50, 20);
    
    bottomMileAmountLabels[0].setBounds(450, 210, 50, 20);
    bottomMileAmountLabels[1].setBounds(500, 210, 50, 20);
    bottomMileAmountLabels[2].setBounds(550, 210, 50, 20);
    bottomMileAmountLabels[3].setBounds(600, 210, 50, 20);
    bottomMileAmountLabels[4].setBounds(650, 210, 50, 20);

    for (int i=0; i<5; i++){
      topMileAmountLabels[i].setFont(new Font("Ariel", Font.PLAIN, 12));
      topMileAmountLabels[i].setForeground(CARD_AMOUNT_RED);
      add(topMileAmountLabels[i]);

      bottomMileAmountLabels[i].setFont(new Font("Ariel", Font.PLAIN, 12));
      bottomMileAmountLabels[i].setForeground(CARD_AMOUNT_BLUE);
      add(bottomMileAmountLabels[i]);
    }
     
  }

  public void actionPerformed(ActionEvent e) {
    String type = e.getActionCommand();
    // System.out.println(type);
    if (type.equals("toRules")){
      Game.changePanel(1);
    }
  }

  public JButton[] getHandButtons(){
    return handCardLabels;
  }

  public JButton[] getRedButtons(){
    return redCardLabels;
  }

  public JButton[] getBlueButtons(){
    return blueCardLabels;
  }

  public JButton getDiscard(){
    return drawCardLabels[1];
  }

  public void highlightLocations(ArrayList<Integer> moves, int phase, int select){
    if(phase == 2) {
       handCardLabels[select].setBorder(yellowLine);
    } else {
      handCardLabels[select].setBorder(greenLine);
    }
    
    for(int L : moves){
      if(phase == 2){
        getButton(L).setBorder(yellowLine);
      } else{
        getButton(L).setBorder(greenLine);
      }
    }
  }

  public void resetHighlights(){
    for (int i=0; i<11; i++){
      if(Game.player){
        redCardLabels[i].setBorder(redLine);
      } else{
        redCardLabels[i].setBorder(blueLine);
      }
    }
    drawCardLabels[0].setBorder(blackLine);
    drawCardLabels[1].setBorder(blackLine);
    for (int i=0; i<11; i++){
      if(Game.player){
        blueCardLabels[i].setBorder(blueLine);
      } else{
        blueCardLabels[i].setBorder(redLine);
      }
      
    }
    for (int i=0; i<7; i++){
      if(Game.player){
        handCardLabels[i].setBorder(blueLine);
      } else{
        handCardLabels[i].setBorder(redLine);
      }
    }

    if(Game.player){
      topMileLabels.setForeground(Color.RED);
      topPileLabels.setForeground(Color.RED);
      bottomMileLabels.setForeground(Color.BLUE);
      bottomPileLabels.setForeground(Color.BLUE);

      for(JLabel j : topMileAmountLabels){
        j.setForeground(CARD_AMOUNT_RED);
      }

      for(JLabel j : bottomMileAmountLabels){
        j.setForeground(CARD_AMOUNT_BLUE);
      }

      
    } else{
      topMileLabels.setForeground(Color.BLUE);
      topPileLabels.setForeground(Color.BLUE);
      bottomMileLabels.setForeground(Color.RED);
      bottomPileLabels.setForeground(Color.RED);

      for(JLabel j : topMileAmountLabels){
        j.setForeground(CARD_AMOUNT_BLUE);
      }

      for(JLabel j : bottomMileAmountLabels){
        j.setForeground(CARD_AMOUNT_RED);
      }
    }
  }

  //put in lengths of distance piles
  public void changeCardAmounts() {
    
  }

  // Returns the JButton associated with a location. 
  private JButton getButton(int index){
    if (index == Game.DISCARD){
      return drawCardLabels[1];
    } else if (index == Game.DRAW){
      return drawCardLabels[0];
    } else if (index == Game.ENEMY_DRIVE){
      return redCardLabels[6];
    } else if (index == Game.ENEMY_SPEED){
      return redCardLabels[5];
    } else if (index == Game.PLAYER_SAFETY_DRIVE){
      return blueCardLabels[0];
    } else if (index == Game.PLAYER_SAFETY_GAS){
      return blueCardLabels[1];
    } else if (index == Game.PLAYER_SAFETY_TIRE){
      return blueCardLabels[2];
    } else if (index == Game.PLAYER_SAFETY_ACCIDENT){
      return blueCardLabels[3];
    } else if (index == Game.PLAYER_DRIVE){
      return blueCardLabels[4];
    } else if (index == Game.PLAYER_SPEED){
      return blueCardLabels[5];
    } else if (index == Game.PLAYER_DISTANCE_25){
      return blueCardLabels[6];
    } else if (index == Game.PLAYER_DISTANCE_50){
      return blueCardLabels[7];
    } else if (index == Game.PLAYER_DISTANCE_75){
      return blueCardLabels[8];
    } else if (index == Game.PLAYER_DISTANCE_100){
      return blueCardLabels[9];
    } else if (index == Game.PLAYER_DISTANCE_200){
      return blueCardLabels[10];
    }
    return null;
  }

  
}