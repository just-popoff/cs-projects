/**
 * Filter that flips the image horizontally.
 */
public class darkenBy10 implements Filter
{
    public void filter(PixelImage pi) {
        Pixel[][] data = pi.getData();
        int red;
        int blue;
        int green;
        
        for (int row = 0; row < data.length; row++) {
            for (int col = 0; col < data[row].length; col++){
                red = data[row][col].getRed();
                blue = data[row][col].getBlue();
                green = data[row][col].getGreen();
                
                if(red > 0 && (red - 10) >= 0)
                    data[row][col].setRed(red - 10);
                else 
                    data[row][col].setRed(0);
                if(blue > 0 && (blue - 10) >= 0)
                    data[row][col].setBlue(blue - 10);
                else 
                    data[row][col].setBlue(0);
                if(green > 0 && (green - 10) >= 0)
                    data[row][col].setGreen(green - 10);
                else 
                    data[row][col].setGreen(0);
            }
        }

        pi.setData(data);
    }
}