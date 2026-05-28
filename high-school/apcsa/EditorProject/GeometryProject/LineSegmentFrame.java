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

public class LineSegmentFrame extends JFrame implements ActionListener
{
    private JLabel x1Label = new JLabel("EndPt 1 x: ");
    private JLabel y1Label = new JLabel("EndPt 1 y: ");
    private JLabel x2Label = new JLabel("Endpt 2 x: ");
    private JLabel y2Label = new JLabel("Endpt 2 y: ");
    
    private TextField x1in = new TextField(3);
    private TextField y1in = new TextField(3);
    private TextField x2in = new TextField(3);
    private TextField y2in = new TextField(3);
    
    private TextField lsOut = new TextField(25);
    private TextField lenOut = new TextField(5);
    private TextField slopeOut = new TextField(5);
    private TextField midOut = new TextField(10);
    
    private JLabel lenLabel = new JLabel("Length: ");
    private JLabel slopeLabel = new JLabel("Slope: ");
    private JLabel midLabel = new JLabel("MidPoint: ");
    
    private JButton calcButton = new JButton("Calculate Values!");
    
    public LineSegmentFrame(String title)
    {
        super (title);
        lsOut.setEditable(false);
        lenOut.setEditable(false);
        slopeOut.setEditable(false);
        midOut.setEditable(false);
        setLayout(new FlowLayout());
        add(x1Label);
        add(x1in);
        add(y1Label);
        add(y1in);
        add(x2Label);
        add(x2in);
        add(y2Label);
        add(y2in);
        add(calcButton);
        add(lsOut);
        add(lenLabel);
        add(lenOut);
        add(slopeLabel);
        add(slopeOut);
        add(midLabel);
        add(midOut);
        
        calcButton.addActionListener(this);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
    }
    public void actionPerformed(ActionEvent e)
    {
        String x1Str = x1in.getText();
        String y1Str = y1in.getText();
        String x2Str = x2in.getText();
        String y2Str = y2in.getText();

        double x1Val = Double.parseDouble(x1Str);
        double y1Val = Double.parseDouble(y1Str);
        double x2Val = Double.parseDouble(x2Str);
        double y2Val = Double.parseDouble(y2Str);
        
        Point endpt1 = new Point(x1Val, y1Val);
        Point endpt2 = new Point(x2Val, y2Val);
        
        LineSegment newSeg = new LineSegment(endpt1, endpt2);
        lsOut.setText(newSeg.toString());
        lenOut.setText(newSeg.length() + "");
        slopeOut.setText(newSeg.slope()+"");
        midOut.setText(newSeg.midPoint()+"");
        repaint();
        
    }
    public static void main(String[] args)
    {
        LineSegmentFrame myLS = new LineSegmentFrame("Enter Line Segment");
        myLS.setBounds(300, 400, 250, 230);
        myLS.setVisible(true);
        
    }
}