/* Project: FirstGUI
 * Author: Justin Popoff
 * Date: 8/29/19
 * Period: 4
 * How to Start: Run main in HelloJustin class */
 
 import java.awt.Color;
 import java.awt.Container;
 import java.awt.FlowLayout;
 import javax.swing.JFrame;
 import javax.swing.JLabel;
 
public class HelloJustin extends JFrame 
{
    public HelloJustin(String myMsg, String myHeader)
    {
        super(myHeader);
        Container c = getContentPane();
        c.setBackground(Color.GRAY);
        c.setLayout(new FlowLayout());
        c.add(new JLabel(myMsg, 10));
    }
    
    public static void main(String[] args)
    {
        HelloJustin firstWindow = new HelloJustin("(¬_¬)   ._.   y a r e   y a r e   d a z e   ._.   (¬_¬)", "Insert Header Here");
        
        firstWindow.setBounds(1000, 700, 300, 100);
        
        firstWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        firstWindow.setVisible(true);
    }
}