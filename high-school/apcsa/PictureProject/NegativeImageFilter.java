/**
 * Filter that flips the image horizontally.
 */
public class NegativeImageFilter implements Filter
{
    public void filter(PixelImage pi) {
        Pixel[][] data = pi.getData();
        int blue;
        int red;
        int green;
        
        for (int row = 0; row < data.length; row++) {
            for (int col = 0; col < data[row].length; col++){
                 blue = data[row][col].getBlue();
                 blue = 255 - blue;
                 data[row][col].setBlue(blue);
                 red = data[row][col].getRed();
                 red = 255 - red;
                 data[row][col].setRed(red);
                 green = data[row][col].getGreen();
                 green = 255 - green;
                 data[row][col].setGreen(green);
                 
            }
        }

        pi.setData(data);
    }
}