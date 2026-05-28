/* 
 * Project: Geometry Project
 * Name: Justin Popoff
 * Date: 9/16/19
 * Period: 4
 * How to Start: run main in this class
 */

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class PointFrame extends JFrame implements ActionListener
{
    private JLabel xLabel = new JLabel("x: ");
    private TextField inX = new TextField(3);
    private JLabel yLabel = new JLabel("y: ");
    private TextField inY = new TextField(3);
    private TextField outText = new TextField(10);
    
    public PointFrame(String title)
    {
        super(title);
        outText.setEditable(false);
        setLayout(new FlowLayout());
        add(xLabel);
        add(inX);
        add(yLabel);
        add(inY);
        add(outText);
        
        inY.addActionListener(this);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
    }
    public void actionPerformed(ActionEvent e)
    {
        String xStr = inX.getText();
        String yStr = inY.getText();
        double xVal = Double.parseDouble(xStr);
        double yVal = Double.parseDouble(yStr);
        
        Point myPoint = new Point(xVal, yVal);
        outText.setText(myPoint.toString());
        repaint();
    }
    public static void main(String[] args)
    {
        PointFrame tester = new PointFrame("Create Point");
        tester.setBounds(300, 400, 300, 100);
        tester.setVisible(true);
    }
}