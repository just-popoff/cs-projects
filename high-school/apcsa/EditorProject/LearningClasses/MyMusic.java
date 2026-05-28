public class MyMusic
{
    private String songTitle;
    private String genre;
    private double length;
    private int rating;
    
    public MyMusic(String sT, String gen, double len, int rat)
    {
        songTitle = sT;
        genre = gen;
        length = len;
        rating = rat;
    }
    public String getST()
    {
        return songTitle;
    }
    public String getGen()
    {
        return genre;
    }
    public double getLen()
    {
        return length;
    }
    public int getRat()
    {
        return rating;
    }
    public String toString() 
    {
        return songTitle + " is a " + genre + " song, " + length + " minutes long, that I rate " + rating;
    }
}