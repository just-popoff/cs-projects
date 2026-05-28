/**
 * Filter that flips the image horizontally.
 */
public class greyScale implements Filter
{
    public void filter(PixelImage pi) {
        Pixel[][] data = pi.getData();
        int red;
        int blue;
        int green;
        int avgCol;
        
        for (int row = 0; row < data.length; row++) {
            for (int col = 0; col < data[row].length; col++){
                 red = data[row][col].getRed();
                 blue = data[row][col].getBlue();
                 green = data[row][col].getGreen();
                 
                 avgCol = (red + blue + green) / 3;
                 
                 data[row][col].setRed(avgCol);
                 data[row][col].setBlue(avgCol);
                 data[row][col].setGreen(avgCol);
            }
        }

        pi.setData(data);
    }
}