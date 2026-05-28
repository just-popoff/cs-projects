/*
 * Project: FirstFrames Project
 * Author: Justin Popoff 
 * Date: 9/4/19
 * Period: 4
 * How to Start: Run FrameRunner main
 */

import java.awt.*;
import javax.swing.*;

public class FrameRunner
{
    public static void main(String[] args)
    {
        MyFrame firstFrame = new MyFrame("First Window", "Hello Bucko!" , 200, 300);
        firstFrame.setVisible(true);
        
        MyFrame secondFrame = new MyFrame("Second Window", "Was Poppin my guy.",  600, 300);
        secondFrame.setVisible(true);
    }
}