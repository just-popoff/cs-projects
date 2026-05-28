/* Project: FirstGUI
 * Author: Justin Popoff
 * Date: 8/29/19
 * Period: 4
 * How to Start: Run main in HelloGUI class */
 
 import java.awt.Color;
 import java.awt.Container;
 import java.awt.FlowLayout;
 import javax.swing.JFrame;
 import javax.swing.JLabel;
 
 public class HelloGUI extends JFrame
{
    public HelloGUI()
    {
        super("GUI Demo");
        Container c = getContentPane();
        c.setBackground(Color.CYAN);
        c.setLayout(new FlowLayout());
        c.add(new JLabel("Hello World!", 10));
    }
    
    public static void main (String[] agrs)
    {
        HelloGUI firstWindow = new HelloGUI();
        
        firstWindow.setBounds(300, 300, 200, 100);
        
        firstWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        firstWindow.setVisible(true);
    }
}