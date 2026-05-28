/*
 * Project: FirstFrames Project
 * Author: Justin Popoff 
 * Date: 9/12/19
 * Period: 4
 * How to Start: Run main in this class
 */

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Clicker extends JFrame implements ActionListener
{
    private JButton bChange;
    private int counter = 0;
    private JLabel label; 
    
    public Clicker(String title)
    {
        super(title);
        setLayout(new FlowLayout());
        
        bChange = new JButton("Click Me!");
        label = new JLabel("Counter:  " + counter);
        
        add(bChange);
        add(label);
        
        bChange.addActionListener(this);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
    public void actionPerformed(ActionEvent e)
    {
        setBounds((int)(Math.random() * 900), (int)(Math.random() * 900), 80, 100);
        counter();
    }
    
    public static void main(String[] args)
    {
        Clicker moveBtn = new Clicker("Clicker Demo");
        
        moveBtn.setBounds((int)(Math.random() * 900), (int)(Math.random() * 900), 80, 100);
        moveBtn.setVisible(true);
    }
    
    public void counter()
    {
        counter++;
        label.setText("Counter:  " + counter);
        repaint();
    }
}