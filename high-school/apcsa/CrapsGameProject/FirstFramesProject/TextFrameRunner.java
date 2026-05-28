package FirstFramesProject;

/*
 * Project: FirstFrames Project
 * Author: Justin Popoff 
 * Date: 9/4/19
 * Period: 4
 * How to Start: Run TextFrameRunner main
 */

public class TextFrameRunner 
{
    public static void main(String[] args)
    {
        FirstTextFrame t1 = new FirstTextFrame("Enter Header Here");
        t1.setVisible(true);
        t1.setSize(300, 200);
    }
}