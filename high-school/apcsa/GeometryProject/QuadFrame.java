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

public class QuadFrame extends JFrame implements ActionListener
{
    private JLabel x1Label = new JLabel("Vertex 1 x: ");
    private JLabel y1Label = new JLabel("Vertex 1 y: ");
    private JLabel x2Label = new JLabel("Vertex 2 x: ");
    private JLabel y2Label = new JLabel("Vertex 2 y: ");
    private JLabel x3Label = new JLabel("Vertex 3 x: ");
    private JLabel y3Label = new JLabel("Vertex 3 y: ");
    private JLabel x4Label = new JLabel("Vertex 4 x: ");
    private JLabel y4Label = new JLabel("Vertex 4 y: ");
    
    private TextField x1in = new TextField(3);
    private TextField y1in = new TextField(3);
    private TextField x2in = new TextField(3);
    private TextField y2in = new TextField(3);
    private TextField x3in = new TextField(3);
    private TextField y3in = new TextField(3);
    private TextField x4in = new TextField(3);
    private TextField y4in = new TextField(3);
    
    private TextField quadOut = new TextField(30);
    private TextField isRectOut = new TextField(5);
    private TextField isParOut = new TextField(5);
    private TextField isRhomOut = new TextField(5);
    private TextField isSquareOut = new TextField(5);
    
    private JLabel rectLabel = new JLabel("   Is a Rectangle: ");
    private JLabel parLabel = new JLabel("Is a Parallelogram: ");
    private JLabel rhomLabel = new JLabel("     Is a Rhombus: ");
    private JLabel squareLabel = new JLabel("    Is a Square: ");
    
    private JButton calcButton = new JButton("Calculate Values!");
    
    public QuadFrame(String title)
    {
        super (title);
        isRectOut.setEditable(false);
        isParOut.setEditable(false);
        quadOut.setEditable(false);
        isRhomOut.setEditable(false);
        isSquareOut.setEditable(false);
        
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
        add(x4Label);
        add(x4in);
        add(y4Label);
        add(y4in);
        add(calcButton);
        add(quadOut);
        add(parLabel);
        add(isParOut);
        add(rectLabel);
        add(isRectOut);
        add(rhomLabel);
        add(isRhomOut);
        add(squareLabel);
        add(isSquareOut);
        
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
        String x4Str = x4in.getText();
        String y4Str = y4in.getText();
        
        double x1Val = Double.parseDouble(x1Str);
        double y1Val = Double.parseDouble(y1Str);
        double x2Val = Double.parseDouble(x2Str);
        double y2Val = Double.parseDouble(y2Str);
        double x3Val = Double.parseDouble(x3Str);
        double y3Val = Double.parseDouble(y3Str);
        double y4Val = Double.parseDouble(y4Str);
        double x4Val = Double.parseDouble(x4Str);
        
        Point vertex1 = new Point(x1Val, y1Val);
        Point vertex2 = new Point(x2Val, y2Val);
        Point vertex3 = new Point(x3Val, y3Val);
        Point vertex4 = new Point(x4Val, y4Val);
        
        Quadrilateral newQuad = new Quadrilateral(vertex1, vertex2, vertex3, vertex4);
        quadOut.setText(newQuad.toString());
        isParOut.setText(newQuad.isParallelogram() + "");
        isRectOut.setText(newQuad.isRectangle()+"");
        isRhomOut.setText(newQuad.isRhombus()+"");
        isSquareOut.setText(newQuad.isSquare()+"");
 
        repaint();
        
    }
    public static void main(String[] args)
    {
        QuadFrame myQuad = new QuadFrame("Enter Quadrilateral");
        myQuad.setBounds(300, 400, 270, 320);
        myQuad.setVisible(true);
        
    }
}
