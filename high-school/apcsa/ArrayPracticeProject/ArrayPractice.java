/* This class is designed to help students have some practice implementing
 * The typical one dimensional array tasks required by the AP FRQs
 * Author: Justin Popoff
 * Date: January 17, 2020
 */
public class ArrayPractice
{
    int[] arr;
    
    public ArrayPractice()
    {
        int[] defaultData = { 7, 3, -2, 14, -23, 78, 6, -15, 0, -2, -2, -23,
                              5, 0, 132, 100, 12, 0, -3, -3, 12};
        arr = defaultData;
    }
    public ArrayPractice(int[] arrGiven)
    {
            arr = arrGiven; 
    }
                 
    /* arrayMax:  find the largest value in the given array */
    public int arrMax()
    {
        int max = arr[0];
        for(int i = 0; i < arr.length - 1; i ++)
        {
            if(arr[i] > max)
                max = arr[i];
        }
        return max;
    }
     /* arrayMin:  find the smallest value in the given array */

    public int arrMin()
    {
        int min = arr[0];
        for(int i = 0; i < arr.length - 1; i++)
        {
            if(arr[i] < min)
                min = arr[i];
        }
        return min;
    }
    /* arrayMean:  find the mean of the values in the given array */
     public double arrMean()
    {
        double count = 0.0;
        for(int i = 0; i < arr.length; i++)
        {
            count += arr[i];
        }
        return count / arr.length;
    }

    /* arrRange:  find the distance between the max and min values 
     *            of the given array
     */
    public int arrRange()
    {
        int max = arr[0];
        int min = arr[0];
        for(int i = 0; i < arr.length - 1; i++)
        {
            if(arr[i] > max)
                max = arr[i];
            if(arr[i] < min)
                min = arr[i];
        }
        return max - min;
    }
    /* arrMaxSegment:  find the maximum value within a part of an array
     *                 start is the item number where the search starts
     *                 end is the last item number searched
     *                 0 <= start < end < arr.length
     */
    public int arrMaxSegment(int start, int end)
    {
       int maxSeg = start;
       for(int i = start; i < end; i++)
       {
           if(arr[i] > maxSeg)
               maxSeg = arr[i];
       }
       return maxSeg;
    }
      /* arrMode:  find the value that appears most often in the given array
                  because this is more difficult, it is optional */
    public int arrMode()
    {
        return 0;
    }
    public boolean isOrdered()
    {
        for(int i = 1; i < arr.length; i++)
        {
            if(arr[i] < arr[i - 1])
                return false;
        }
        return true;
    }
    public static void main(String[] args)
    {
        ArrayPractice defaultArr = new ArrayPractice();
        System.out.println(" Testing the default array ");
        System.out.println("---------------------------");
        System.out.println("      Should be      Actual");
        System.out.println("Max     132           " + defaultArr.arrMax());
        System.out.println("Min     -23           " + defaultArr.arrMin());
        System.out.println("Mean    14.095        " + defaultArr.arrMean());
        System.out.println("Range   155           " + defaultArr.arrRange());
        System.out.println("MaxSeg   78           " + defaultArr.arrMaxSegment(2, 7));
        System.out.println("Mode    -2            " + defaultArr.arrMax());
        System.out.println("ordered false         " + defaultArr.isOrdered());
        
        int[] BoundaryTest = {1, 1};
        ArrayPractice secondOne = new ArrayPractice(BoundaryTest);
        System.out.println(" Testing the default array ");
        System.out.println("---------------------------");
        System.out.println("      Should be      Actual");
        System.out.println("Max       1           " + secondOne.arrMax());
        System.out.println("Min       1           " + secondOne.arrMin());
        System.out.println("Mean     1.0          " + secondOne.arrMean());
        System.out.println("Range     0           " + secondOne.arrRange());
        System.out.println("MaxSeg    1           " + secondOne.arrMaxSegment(0, 1));
        System.out.println("Mode      1           " + secondOne.arrMax());
        System.out.println("ordered true          " + secondOne.isOrdered());
    }
}