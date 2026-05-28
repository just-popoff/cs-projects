/*
 * Project: FirstFrames Project
 * Author: Justin Popoff 
 * Date: 9/4/19
 * Period: 4
 * How to Start: Run FrameRunner main
 */

import java.awt.*;
import javax.swing.*;

public class TwoFrmaes
{
    public static void main(String[] args)
    {
        int height = 100, width = 200;
        JFrame master = new JFrame("Click to Close Everything");
        JFrame child = new JFrame("Click to Close Just This");
        JFrame fito = new JFrame("Click to Close Just This");
        JFrame mrWithers = new JFrame("Click to Close Just This");
        
        master.setVisible(true);
        master.setBounds(200, 300, 400, 300);
        master.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        child.setVisible(true);
        child.setBounds(400, 600, 300, 200);
        child.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        fito.setVisible(true);
        fito.setBounds(600, 700, 200, 100);
        fito.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        mrWithers.setVisible(true);
        mrWithers.setBounds(800, 900, 100, 50);
        mrWithers.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    }
}