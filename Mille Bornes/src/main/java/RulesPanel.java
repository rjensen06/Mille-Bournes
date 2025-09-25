import java.awt.*;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.border.Border;
import javax.imageio.ImageIO;
import java.awt.Color;

public class RulesPanel extends JScrollPane implements ActionListener {
  private JPanel rules;
  private JButton closeButton;
  private JLabel goal, possibleMoves, cardDescrip, pileDescrip, directions, cardguidePic;
  private final Color LGREEN = new Color(199,219,111);
  private final Color GREEN = new Color(56,118,29);

  public void actionPerformed(ActionEvent e) {
    String event = e.getActionCommand();
    if (event.equals("close")) {
      Game.changePanel(4);
    }
  }

  public RulesPanel(){
    setSize(700, 500);

    //creates panel to be added to scrollabel panel (this panel which will be created in main game class)
    rules = new JPanel() {
      public void paintComponent(Graphics g) {
        super.paintComponent(g);
        //create top rectangle
        g.setColor(Color.BLACK);
        g.setFont(new Font("Monospaced", Font.PLAIN, 15));
        g.drawRect(44, 9+30, 601, 101);
        g.setColor(Color.RED);
        g.fillRect(45, 10+30, 600, 100);

        //add label for card guide image
        g.setFont(new Font("Monospaced", Font.BOLD, 15));
        g.drawString("Hazards", 330, 620+30);

        //create title
        g.setColor(Color.BLACK);
        g.setFont(new Font("SANS_SERIF", Font.BOLD, 55));
        g.drawString("Rules", 265, 75+30);
        g.setColor(Color.WHITE);
        g.drawString("Rules", 258, 75+30);

        //add labels for card guide image
        g.setFont(new Font("Monospaced", Font.BOLD, 15));
        g.setColor(LGREEN);
        g.drawString("Remedies", 330, 680+30);
        g.setColor(GREEN);
        g.drawString("Safeties", 330, 750+30);

        //draw lines between each section
        g.setColor(Color.BLACK);
        g.fillRect(45, 200, 600, 2);
        g.fillRect(45, 570+20, 600, 2);
        g.fillRect(45, 790+40, 600, 2);
        g.fillRect(45, 1010+60, 600, 2);
      }
    };

    //add autoscrolls
    rules.setAutoscrolls(true);
    //set inside panel as longer length
    //so that scrollbar appears on right
    getVerticalScrollBar().setUnitIncrement(12);
    rules.setPreferredSize(new Dimension(700, 1250));
    //set the inside panel of the scroll panel to the rules panel
    setViewportView(rules);

    rules.setLayout(null);

    //create close button for panel to switch back to previous panel
    closeButton = new JButton("close");
    closeButton.setBounds(600, 5, 75, 25);
    closeButton.addActionListener(this);
    closeButton.setActionCommand("close");
    rules.add(closeButton);

    //create text labels for directions
    goal = new JLabel("<html><strong>Goal: Collect 1000 miles</strong></html>");
    possibleMoves = new JLabel(
    "<html>Possible moves:<br/>"
    +"<ol><li>Play distance card</li>Each one represents a distance of 25, 50, 75, 100 or 200 miles. When played, they are added together to determine the distance travelled.<br/> "
    +"<br/><li>Play hazard card</li>There are 18 Hazard Cards: 3 Out of Gas, 3 Flat Tire, 3 Accident, 4 Speed Limit, and 5 Stop. <br/>Hazard cards are used to stop or limit the opponent’s ability to play distance cards.<br/> "
    +"<br/><li>Play remedy card</li>There are 38 Remedy Cards: 6 Gasoline, 6 Spare Tire, 6 Repair, 6 End of Limit, and 14 Roll. <br/>Remedy cards are used to combat a hazard. Each remedy card solves a specific hazard. After a Remedy is played, distance card can be played normally.<br/> "
    +"<br/><li>Play safety card</li>There are 4 Safety Cards: 1 Extra Tank, 1 Puncture-Proof, 1 Driving Ace, and 1 Right of Way. <br/>After a Safety card is played any corresponding hazard card will not affect the player. The player can take another turn when a safety card is played.</ol>"
    +"</html>");
    cardDescrip = new JLabel("<html>The figure to the right shows how the cards relate to each other. <br/>For each Hazard Card there is a corresponding  Remedy Card that overcomes the hazard. There is also a corresponding Safety Card that not only overcomes the hazard but also prevents it from occurring again (you also gain a turn).</html>");
    pileDescrip = new JLabel("<html>The game is organized where each player has a \"drive\" pile where hazards and remedies can be played on. The game starts with a drive card on the drive pile, allowing the player to play distance cards. If there is a hazard card on the drive pile (excluding speed limit, which has its own pile), the player cannot play distance cards, and has to play a remedy or safety card to counteract it. The speed pile is where the speed limit card can be played, which restricts the maximum distance card that can be played to 50 miles, and requires the specific remedy/safety card. <br/><br/>Each player has their own safety pile where the safety cards can be played, which grants immunity to a specific hazard for the game. Each player also has a distance pile, where their distance cards can be played. At the center of the board is a draw pile which contains cards where each player must draw from, and a discard pile to discard cards.</html>");
    directions = new JLabel("<html>To start the game, someone is chosen to go first. Each player then draws 6 cards from the pile, and will start with a drive card on their drive pile to allow them to play distance cards. When it is someone’s turn, the player must either draw a card from the draw pile or draw a card from the top of the discard pile so that they have 7 cards on their hand. Then, they can play a card of their choice. If they play a safety card, then they gain a turn and can draw and play a card again. The goal of the game is to reach 1000 miles by playing distance cards on your distance pile. </html>");
    cardguidePic = new JLabel(new ImageIcon("Images/cardguide.png"));

    //add directions to panel
    goal.setBounds(20, 160, 200, 30);
    //goal.setBorder(BorderFactory.createLineBorder(Color.BLACK));
    rules.add(goal);

    possibleMoves.setVerticalAlignment(JLabel.TOP);
    possibleMoves.setBounds(20, 190+20+10, 640, 350);
    rules.add(possibleMoves);

    cardDescrip.setBounds(20, 560+20+30, 300, 200);
    rules.add(cardDescrip);

    pileDescrip.setBounds(20, 780+20+50, 640, 200);
    rules.add(pileDescrip);

    directions.setBounds(20, 1000+20+70, 640, 120);
    rules.add(directions);

    cardguidePic.setBounds(340, 565+20+30, 310, 190);
    rules.add(cardguidePic);
  }
}