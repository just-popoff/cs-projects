/*
 * Project: FirstFrames Project
 * Author: Justin Popoff 
 * Date: 9/4/19
 * Period: 4
 * How to Start: Run ButtonRunner2 main
 */

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class ButtonFrame2 extends JFrame implements ActionListener
{
    private JButton bChange;
    private int counter;
    public Color bCol[] = {Color.RED, Color.BLUE, Color.YELLOW, Color.GREEN, Color.PINK};
    
    public ButtonFrame2(String tlt)
    {
        super(tlt);
        bChange = new JButton("Click Me!");
        setLayout(new FlowLayout());
        bChange.addActionListener(this);
        add(bChange);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
    public void actionPerformed(ActionEvent e)
    {
        getContentPane().setBackground(Color.RED);
        repaint();
        countIt();
    }
    
    public void countIt()
    {
        if(counter >= 5)
        {
            counter = 0;
        }
        getContentPane().setBackground(bCol[counter]);
        counter++;
        repaint();
    }
}