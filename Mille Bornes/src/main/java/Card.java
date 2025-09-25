import javax.swing.*;
import java.awt.Image;

public class Card{
  // Main types
  public static final int DISTANCE = 20;
  public static final int REMEDY = 21;
  public static final int SAFETY =  22;
  public static final int HAZARD = 23;

  // Secondary Types --> the drive/speed safety will be type DRIVE, distance will be its number
  public static final int DRIVE = 40;
  public static final int SPEED = 41;
  public static final int GAS =  42;
  public static final int TIRE = 43;
  public static final int ACCIDENT = 44;

  //Speed limit
  public static final int SPEED_LIMIT = 50;

  // The main card type and its secondary type
  private int type;
  private int secondary;

  Card(int type, int secondary){
    this.type = type;
    this.secondary = secondary;
  }

  public int getType(){return type;}
  public int getSecondary(){return secondary;}

  // Use this for images + testing
  public String toString(){
    String s = "";

    if(type == DISTANCE){
      s += secondary + "_miles"; //
    } else if (type == REMEDY){
      if(secondary == DRIVE){
        s += "drive"; //
      } else if(secondary == SPEED){
        s+= "end_of_limit"; //
      } else if(secondary == GAS){
        s+= "gasoline"; //
      } else if(secondary == TIRE){
        s+= "spare_tire"; //
      } else if(secondary  == ACCIDENT){
        s+= "repairs"; //
      }

    } else if(type == SAFETY){
      if(secondary == DRIVE || secondary == SPEED){
        s+= "right_of_way"; 
      }else if(secondary == GAS){
        s+= "extra_tank"; 
      } else if(secondary == TIRE){
        s+= "puncture_proof"; //
      } else if(secondary  == ACCIDENT){
        s+= "driving_ace"; //
      }
    } else if(type == HAZARD){
      if(secondary == DRIVE){
        s+= "stop"; //
      } else if(secondary == SPEED){
        s+= "speed_limit"; //
      } else if(secondary == GAS){
        s+= "out_of_gas"; //
      } else if(secondary == TIRE){
        s+= "flat_tire"; //
      } else if(secondary == ACCIDENT){
        s+= "accident"; //
      }
    }
    return s;
  }

  // Returns the image associated with this card
  public ImageIcon getImage(){
    String s = toString();

    ImageIcon Card_UNSCALED = new ImageIcon("Images/" + s + ".png");
    Image CardImage = Card_UNSCALED.getImage();
    CardImage = CardImage.getScaledInstance(40, 50, java.awt.Image.SCALE_SMOOTH);
    ImageIcon Card = new ImageIcon(CardImage);

    return Card;
  }

}