public class car
{
    private int year;
    private String model;
    private String color;
    private String make;
    private boolean isStick;
    
    public car(int yr, String md, String cl, String mk, boolean isS)
    {
        year = yr;
        model = md;
        color = cl;
        make = mk;
        isStick = isS;
    }
    public int getYear()
    {
        return year;
    }
    public String getModel()
    {
        return model;
    }
    public String getColor()
    {
        return color;
    }
    public String getMake()
    {
        return make;
    }
    public boolean getIsStick()
    {
        return isStick;
    }
    public String toString()
    {
        return "A " + color + " " + year + " " + make + " " + model;
    }
}
