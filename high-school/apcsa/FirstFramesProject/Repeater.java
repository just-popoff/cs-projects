/*
 * Project: FirstFrames Project
 * Author: Justin Popoff 
 * Date: 9/4/19
 * Period: 4
 * How to Start: Run main in this class
 */

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Repeater extends JFrame implements ActionListener
{
    private JButton BChange;
    
    JLabel inLabel = new JLabel("Enter Your Name:   ");
    TextField inText = new TextField(15);
    
    JLabel outLabel = new JLabel("Here is Your Name:   ");
    TextField outText = new TextField(15);
    
    JLabel inLabel2 = new JLabel("Enter Your Birthday:   ");
    TextField inText2 = new TextField(15);
    
    JLabel outLabel2 = new JLabel("Here is Your Birthday:   ");
    TextField outText2 = new TextField(15);
    
    public Repeater(String title)
    {
        super(title);
        outText.setEditable(false);
        outText2.setEditable(false);
        setLayout(new FlowLayout());
        add(inLabel);
        add(inText);
        add(outLabel);
        add(outText);
        
        add(inLabel2);
        add(inText2);
        add(outLabel2);
        add(outText2);
        
        inText.addActionListener(this);
        inText2.addActionListener(this);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
    public void actionPerformed(ActionEvent e)
    {
        String name = inText.getText();
        outText.setText(name);
        String birthday = inText2.getText();
        outText2.setText(birthday);
        repaint();
    }
    
    public static void main(String[] args)
    {
        Repeater echo = new Repeater("Echo Back");
        echo.setBounds(300, 400, 300, 200);
        echo.setVisible(true);
    }
}