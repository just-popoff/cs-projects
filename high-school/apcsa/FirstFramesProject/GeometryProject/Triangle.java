/* 
 * Project: Geometry Project
 * Name: Justin Popoff
 * Date: 9/26/19
 * Period: 4
 * How to Start: run main in TriangleFrame
 */

public class Triangle
{
    //fields
    private Point vertex1;
    private Point vertex2;
    private Point vertex3;
    private LineSegment s1;
    private LineSegment s2;
    private LineSegment s3;
    
    //constructor
    public Triangle(Point v1, Point v2, Point v3)
    {
        vertex1 = v1;
        vertex2 = v2;
        vertex3 = v3;
        
        s1 = new LineSegment(vertex1, vertex2);
        s2 = new LineSegment(vertex2, vertex3);
        s3 = new LineSegment(vertex3, vertex1);
    }
    
    //methods
    public Point getVertex1()
    {
        return vertex1;
    }
    
    public Point getVertex2()
    {
        return vertex2;
    }
    
    public Point getVertex3()
    {
        return vertex3;
    }
    
    public double perimeter()
    {
        double perim = s1.length() + s2.length() + s3.length();
        return perim;
    }
    
    public double area()
    {   
        //This is calculating area using Heron's formula 
        double sVal = ((s1.length() + s2.length() + s3.length()) / 2);
        double sValA = sVal - s1.length();
        double sValB = sVal - s2.length();
        double sValC = sVal - s3.length();
        double areaVal = Math.sqrt(sVal * sValA * sValB * sValC);
        return areaVal;
    }
    
    public String toString()
    {
        return vertex1 + "-" + vertex2 + "-" + vertex2;
    }
}