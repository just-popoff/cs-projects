/* 
 * Project: Geometry Project
 * Name: Justin Popoff
 * Date: 9//19
 * Period: 4
 * How to Start: run main in LineSegmentFrame
 */

public class LineSegment
{
    //fields
    private Point endPoint1;
    private Point endPoint2;
    
    //constructor
    public LineSegment(Point p1, Point p2)
    {
        endPoint1 = p1;
        endPoint2 = p2;
    }
    
    //methods
    public Point getEndPoint1()
    {
        return endPoint1;
    }
    
    public Point getEndPoint2()
    {
        return endPoint2;
    }
    
    public double length()
    {
        //this is calculating length using the distance formula
        double xDiff = (endPoint1.getX() - endPoint2.getX());
        double yDiff = (endPoint1.getY() - endPoint2.getY());
        double xDiffSq = Math.pow(xDiff, 2);
        double yDiffSq = Math.pow(yDiff, 2);
        return Math.sqrt(xDiffSq + yDiffSq);
    }
    
    public double slope()
    {
        //this is calculating slope using the slope formula
        double yDiff = (endPoint1.getY() - endPoint2.getY());
        double xDiff = (endPoint1.getX() - endPoint2.getX());
        return yDiff / xDiff;
    }
    
    public Point midPoint()
    {
        //this is calculating the midpoint using the midpoint formual
        double xSum = endPoint1.getX() + endPoint2.getX();
        double ySum = endPoint1.getY() + endPoint2.getY();
        Point midPoint = new Point((xSum / 2), (ySum / 2));
        return midPoint;
    }
    
    public String toString()
    {
        return endPoint1.toString() + " " + endPoint2.toString();
    }
}