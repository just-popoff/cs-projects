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

public class TriangleFrame extends JFrame implements ActionListener
{
    private JLabel x1Label = new JLabel("Vertex 1 x: ");
    private JLabel y1Label = new JLabel("Vertex 1 y: ");
    private JLabel x2Label = new JLabel("Vertex 2 x: ");
    private JLabel y2Label = new JLabel("Vertex 2 y: ");
    private JLabel x3Label = new JLabel("Vertex 3 x: ");
    private JLabel y3Label = new JLabel("Vertex 3 y: ");
    
    private TextField x1in = new TextField(3);
    private TextField y1in = new TextField(3);
    private TextField x2in = new TextField(3);
    private TextField y2in = new TextField(3);
    private TextField x3in = new TextField(3);
    private TextField y3in = new TextField(3);
    
    private TextField triOut = new TextField(25);
    private TextField perOut = new TextField(5);
    private TextField areaOut = new TextField(5);
        
    private JLabel perLabel = new JLabel("Perimeter: ");
    private JLabel areaLabel = new JLabel("Area: ");
    
    private JButton calcButton = new JButton("Calculate Values!");
    
    public TriangleFrame(String title)
    {
        super (title);
        triOut.setEditable(false);
        perOut.setEditable(false);
        areaOut.setEditable(false);
        
        setLayout(new FlowLayout());
        add(x1Label);
        add(x1in);
        add(y1Label);
        add(y1in);
        add(x2Label);
        add(x2in);
        add(y2Label);
        add(y2in);
        add(x3Label);
        add(x3in);
        add(y3Label);
        add(y3in);
        add(calcButton);
        add(triOut);
        add(perLabel);
        add(perOut);
        add(areaLabel);
        add(areaOut);

        
        calcButton.addActionListener(this);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
    }
    public void actionPerformed(ActionEvent e)
    {
        String x1Str = x1in.getText();
        String y1Str = y1in.getText();
        String x2Str = x2in.getText();
        String y2Str = y2in.getText();
        String x3Str = x3in.getText();
        String y3Str = y3in.getText();
        
        double x1Val = Double.parseDouble(x1Str);
        double y1Val = Double.parseDouble(y1Str);
        double x2Val = Double.parseDouble(x2Str);
        double y2Val = Double.parseDouble(y2Str);
        double x3Val = Double.parseDouble(x3Str);
        double y3Val = Double.parseDouble(y3Str);
        
        Point vertex1 = new Point(x1Val, y1Val);
        Point vertex2 = new Point(x2Val, y2Val);
        Point vertex3 = new Point(x3Val, y3Val);
        
        Triangle newTri = new Triangle(vertex1, vertex2, vertex3);
        triOut.setText(newTri.toString());
        perOut.setText(newTri.perimeter() + "");
        areaOut.setText(newTri.area()+"");
 
        repaint();
        
    }
    public static void main(String[] args)
    {
        TriangleFrame myTri = new TriangleFrame("Enter Triangle");
        myTri.setBounds(300, 400, 270, 230);
        myTri.setVisible(true);
        
    }
}