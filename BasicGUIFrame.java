
package za.ac.tut.ui.BasiGUIFrameLesson2;

import java.awt.Color;
import javax.swing.JFrame;

public class BasicGUIFrame extends JFrame{
  public BasicGUIFrame(){
      setTitle("Sizuzile Lihle Mhlauli");
      setSize(500,550);
      setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      setResizable(false);
      getContentPane().setBackground(Color.GRAY);
      setVisible(true);
  }  
}
