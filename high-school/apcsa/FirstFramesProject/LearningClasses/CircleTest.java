public class CircleTest
{
    public static void main(String[] args)
    {
        Circle myCircle = new Circle(6.4);
        Circle my2ndCircle = new Circle(5.5);
        
        double area1 = myCircle.getArea();
        System.out.println(area1);
        
        System.out.println(myCircle.getArea());
        System.out.println(my2ndCircle.getArea());
    }
}