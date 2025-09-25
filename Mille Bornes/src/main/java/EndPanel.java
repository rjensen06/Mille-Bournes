import java.awt.*;
import javax.swing.*;
import javax.swing.border.Border;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class EndPanel extends JPanel implements ActionListener{
  JLabel flagLabel;
  JButton playAgain;
  JLabel resultText;
  public void paintComponent(Graphics g) {
    super.paintComponent(g);
    g.setColor(Color.BLACK);
    g.drawRect(3, 3, 694, 394);
    g.setColor(Color.RED);
    g.fillRect(4, 130, 450, 50);
    g.fillRect(4, 210, 530, 50);
    g.fillRect(400, 80, 296, 50);
    g.fillRect(480, 160, 216, 50);
    g.setColor(Color.WHITE);
    g.setFont(new Font("Archivo Black", Font.BOLD, 50));
  }

  public EndPanel(boolean solo, boolean win){
    setSize(700, 400);
    setLayout(null);
    Border blackLine = BorderFactory.createLineBorder(Color.black);

    ImageIcon flag = new ImageIcon("Images/flag.png");
    Image flagImage = flag.getImage();
    flagImage = flagImage.getScaledInstance(200, 200, java.awt.Image.SCALE_SMOOTH);
    flag = new ImageIcon(flagImage);
    flagLabel = new JLabel(flag);
    flagLabel.setBounds(470, 170, 200, 200);
    add(flagLabel);

    playAgain = new JButton("Play Again?");
    playAgain.setBounds(200, 320, 140, 40);
    playAgain.setBorder(blackLine);
    playAgain.setBackground(Color.red);
    playAgain.addActionListener(this);
    playAgain.setActionCommand("restart");

    resultText = new JLabel("");
    resultText.setBounds(20, 110, 700, 100);
    resultText.setFont(new Font("Archivo Black", Font.BOLD, 80));
    resultText.setForeground(Color.BLACK);


    add(playAgain);
    //Displays player 2 wins if win is false and solo is false\

    // You can ignore the solo stuff since there is no ai player
    if (solo && win){
      flagLabel.setVisible(true);
      resultText.setText("You Won!");
    } else if (solo){
      flagLabel.setVisible(false);
      resultText.setText("You Lost!");
    } else{
      flagLabel.setVisible(true);
      resultText.setText("PlayerNa Won!");
    }
    
    add(resultText);
  }

  public void winnerName(String name){
    resultText.setText(name + " Won!");
  }

  public void actionPerformed(ActionEvent e) {
    String event = e.getActionCommand();

    // Change the panel to the start screen, restart the game as well.
    if (event.equals("restart")) {
      //restart game
      Game.clearGame();
      Game.changePanel(0);
    }
  }
}