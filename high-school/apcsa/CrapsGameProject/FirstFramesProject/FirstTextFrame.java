package FirstFramesProject;

/*
 * Project: FirstFrames Project
 * Author: Justin Popoff 
 * Date: 9/4/19
 * Period: 4
 * How to Start: Run TextFrameRunner main
 */

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class FirstTextFrame extends JFrame
{
    JTextField text;
    JLabel nameField;
    JTextField text2;
    JLabel lastNameField;
    
    public FirstTextFrame(String title)
    {
        super(title);
        text = new JTextField(15);
        text2 = new JTextField(15);
        nameField = new JLabel("First Name:");
        lastNameField = new JLabel("Last Name:");
        setLayout(new FlowLayout());
        add(nameField);
        add(text);
        add(lastNameField);
        add(text2);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}