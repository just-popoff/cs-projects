/**
 * Filter that flips the image horizontally.
 */
public class LaplacianFilter implements Filter
{
    public void filter(PixelImage pi) {
        Pixel[][] data = pi.getData();
        Pixel[][] temp = pi.getData();
        
        for (int row = 1; row < data.length - 1; row++) {
            for (int col = 1; col < data[row].length - 1; col++){
                int blue = (temp[row][col].getBlue() * 8) + (temp[row - 1][col].getBlue() * -1) + (temp[row + 1][col].getBlue() * -1) + (temp[row][col - 1].getBlue() * -1)
                     + (temp[row][col + 1].getBlue() * -1) + (temp[row - 1][col - 1].getBlue() * -1) + (temp[row - 1][col + 1].getBlue() * -1) + (temp[row + 1][col - 1].getBlue() * -1) + (temp[row + 1][col + 1].getBlue() * -1);
                     
                int red = (temp[row][col].getRed() * 8) + (temp[row - 1][col].getRed() * -1) + (temp[row + 1][col].getRed() * -1) + (temp[row][col - 1].getRed() * -1)
                     + (temp[row][col + 1].getRed() * -1) + (temp[row - 1][col - 1].getRed() * -1) + (temp[row - 1][col + 1].getRed() * -1) + (temp[row + 1][col - 1].getRed() * -1) + (temp[row + 1][col + 1].getRed() * -1);
                     
                int green = (temp[row][col].getGreen() * 8) + (temp[row - 1][col].getGreen() * -1) + (temp[row + 1][col].getGreen() * -1) + (temp[row][col - 1].getGreen() * -1)
                     + (temp[row][col + 1].getGreen() * -1) + (temp[row - 1][col - 1].getGreen() * -1) + (temp[row - 1][col + 1].getGreen() * -1) + (temp[row + 1][col - 1].getGreen() * -1) + (temp[row + 1][col + 1].getGreen() * -1);
                
                if(blue < 0)
                    data[row][col].setBlue(0);
                else if(blue > 255)
                    data[row][col].setBlue(255);
                else
                    data[row][col].setBlue(blue);
                
                if(red < 0)
                    data[row][col].setRed(0);
                else if(red > 255)
                    data[row][col].setRed(255);
                else 
                    data[row][col].setRed(red);
                    
                if(green < 0)
                    data[row][col].setGreen(0);
                else if(green > 255)
                    data[row][col].setGreen(255);
                else 
                    data[row][col].setGreen(green);
            }
        }
        pi.setData(data);
    }
}