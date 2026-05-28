/*
 * Project: FirstFrames Project
 * Author: Justin Popoff 
 * Date: 9/11/19
 * Period: 4
 * How to Start: Run main in this class
 */

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class TempCon extends JFrame implements ActionListener
{
    private JButton bChange;
    
    JLabel inLabel = new JLabel("Farenheit:  ");
    TextField inText = new TextField(15);
    
    JLabel outLabel = new JLabel("Celcuis:  ");
    TextField outText = new TextField(15);
    
    public TempCon(String title)
    {
        super(title);
        outText.setEditable(false);
        setLayout(new FlowLayout());
        
        bChange = new JButton("Convert");
        
        add(inLabel);
        add(inText);
        add(outLabel);
        add(outText);
        add(bChange);
        
        bChange.addActionListener(this);
        inText.addActionListener(this);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
    public void actionPerformed(ActionEvent e)
    {
        String farenString = inText.getText();
        int faren = Integer.parseInt(farenString);
        int cel = converter(faren);
        String celString = cel + "";
        outText.setText(celString);
        repaint();
    }
    
    public static void main(String[] args)
    {
        TempCon tempCon = new TempCon("Temperature Converter");
        tempCon.setBounds(300, 400, 200, 200);
        tempCon.setVisible(true);
    }
    
    public int converter(int faren)
    {
        return ((faren - 32) * 5/9);
    }
}