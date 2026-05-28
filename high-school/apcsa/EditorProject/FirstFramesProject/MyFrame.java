/*
 * Project: FirstFrames Project
 * Author: Justin Popoff 
 * Date: 9/4/19
 * Period: 4
 * How to Start: Run FrameRunner main
 */

import java.awt.*;
import javax.swing.*;

public class MyFrame extends JFrame
{
    private JLabel label;
    private String myLabel;
    
    public MyFrame(String title, String myLabel, int x, int y)
    {
        super(title);
        setBounds(x, y, 300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        setLayout(new FlowLayout());
        label = new JLabel(myLabel);
        add(label);
        
        setLayout(new FlowLayout());
        label = new JLabel("asdasd");
        add(label);
    }
}