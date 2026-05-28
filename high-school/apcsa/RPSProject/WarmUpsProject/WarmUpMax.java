public class WarmUpMax
{
    public static void main(String[] args)
    {
        int i = 1, j = 2, k = 3, m = -1, n = -2;
        
        System.out.println("Expected 3, Actual: " + Max(i,j,k));
        System.out.println("Expected 1, Actual: " + Max(i, m, n));
        System.out.println("Expected 0, Actual: " + Max(m, 0, n));
        System.out.println("Expected -1, Actual: " + Max(-1, -2, -3));
        System.out.println("Expected 100, Actual: " + Max(100, 100, 99));
        System.out.println("Expected 3, Actual: " + Max(0, 0, 3));
        System.out.println("Expected 3, Actual: " + Max(3, 3, 0));
        System.out.println("Expected 5, Actual: " + Max(5, 5, 5));
        System.out.println("Expected 10, Actual: " + Max(10, 10, 10));
    }
    
    public static int Max(int a, int b, int c)
    {
        if(a >= b && a >= c)
        {
            return a;
        } 
        else if (b >= a && b >= c)
        {
            return b;
        }
        else
        {
            return c;
        }
    }
}
