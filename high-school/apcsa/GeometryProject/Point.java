/* 
 * Project: Geometry Project
 * Name: Justin Popoff
 * Date: 9/26/19
 * Period: 4
 * How to Start: run main in PointFrame
 */

public class Point
{
    //fields
    private double pointX;
    private double pointY;
    
    //constructor
    public Point(double xVal, double yVal)
    {
        pointX = xVal;
        pointY = yVal;
    }
    
    //methods
    public Point()
    {
        pointX = 0;
        pointY = 0;
    }
    
    public double getX()
    {
        return pointX;
    }
    
    public double getY()
    {
        return pointY;
    }
    
    public String toString()
    {
        return "(" + pointX + ", " + pointY + ")";
    }
}