/*
 * Project: FirstFrames Project
 * Author: Justin Popoff 
 * Date: 9/4/19
 * Period: 4
 * How to Start: Run ButtonRunner main
 */

import java.awt.*;
import javax.swing.*;

public class ButtonFrame extends JFrame
{
   private JButton bChange; // reference to a button object
   
   ButtonFrame(String title)
   {
       super(title);
       setLayout(new FlowLayout());
       
       bChange = new JButton("Click Me!");
       add(bChange);
       setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
   }
}