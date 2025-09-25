import java.awt.*;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.imageio.ImageIO;

public class TitlePanel extends JPanel implements ActionListener{
  private JTextField p1Name, p2Name;
  private JCheckBox pOrderSelect;
  private JButton start, ruleButton;
  private String p1NameString, p2NameString;
  //private boolean ai;

  public void paintComponent(Graphics g) {
    super.paintComponent(g);
    g.setColor(Color.BLACK);

    //Create labels for input fields
    g.setFont(new Font("Monospaced", Font.PLAIN, 15));
    g.drawString("Player 1 Name : ", 20, 240);
    g.drawString("Player 2 Name : ", 20, 285);

    //create rules label
    g.setFont(new Font("Monospaced", Font.PLAIN, 20));
    g.drawString("Click for the RULES", 385, 190);

    //create top red rectangle
    g.drawRect(0, 0, 700, 125);
    g.setColor(Color.RED);
    g.fillRect(0, 0, 700, 125);

    //Create Title
    g.setColor(Color.BLACK);
    g.setFont(new Font("SANS_SERIF", Font.BOLD, 55));
    g.drawString("Mille", 280, 50);
    g.drawString("Bournes", 235, 110);
    g.setColor(Color.WHITE);
    g.drawString("Mille", 273, 50);
    g.drawString("Bournes", 227, 110);
  }

  public TitlePanel(){
    setSize(700, 500);
    setLayout(null);

    //create and add start button to move to main panel
    start = new JButton("START");
    start.setBounds(300, 355, 100, 50);
    start.setActionCommand("toStart");
    start.addActionListener(this);
    add(start);

    //create and add rule button to move to rules panel
    ruleButton = new JButton("RULES");
    ruleButton.setBounds(550, 165, 80, 30);
    ruleButton.setActionCommand("toRules");
    ruleButton.addActionListener(this);
    add(ruleButton);

    //create text input fields for player names
    p1Name = new JTextField();
    //parameters: left, top, length, width
    p1Name.setBounds(180, 220, 165, 30);
    add(p1Name);

    p2Name = new JTextField();
    p2Name.setBounds(180, 265, 165, 30);
    add(p2Name);

    //create checkbox for if ai player is wanted
    // aiSelect = new JCheckBox(" AI Player? ");
    // aiSelect.setBounds(20, 150, 215, 30);
    // add(aiSelect);
    // aiSelect.addActionListener(this);
    // aiSelect.setActionCommand("aiCheck");

    //create checkbox for player order if two humans
    pOrderSelect = new JCheckBox(" Player 1 goes first? ");
    pOrderSelect.setSelected(true);
    pOrderSelect.setBounds(20, 150, 215, 30);
    add(pOrderSelect);

  }

  public void actionPerformed(ActionEvent e) {
    String event = e.getActionCommand();
    //checks if ai player was seleccted
    // if (event.equals("aiCheck")) {
    //   if (aiSelect.isSelected()) {
    //     //clear and disable player 2 input field
    //     p2Name.setText("");
    //     p2Name.setEnabled(false);
    //   } else {
    //     p2Name.setEnabled(true);
    //   }
    // }
    if (event.equals("toRules")){
      Game.changePanel(1);
    } else if (event.equals("toStart")){
      Game.changePanel(2);
      p1NameString = p1Name.getText();
      if (p1NameString.equals("")){
        p1NameString = "Player 1";
      }
        
      
      //if (!aiSelect.isSelected()) {
        p2NameString = p2Name.getText();
        if (p2NameString.equals("")){
          p2NameString = "Player 2";
        }
          
      
      //} else {
       // p2NameString = "AI";
      //}
      // System.out.println(pOrderSelect.isSelected());
      // System.out.println(p1NameString);
      // System.out.println(p2NameString);
      
      Game.p1.setName(p1NameString);
      Game.p2.setName(p2NameString);

      
      // use get player
      if (!pOrderSelect.isSelected()){
        Game.player = false;
      }

      Game.updateGame();
	
      
    }
  }
}