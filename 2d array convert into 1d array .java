mport java.util.Arrays;// import array library 

public class Main { // class decelaration 
      
    public static void main(String[] args) {// main program here program starts 
    //creating a 2D array grayscale pixel values
    int[][] pixels = {
            {255, 120, 50},// first row of pixel value
            {40, 200, 10}, // second row of pixel value
            {0, 0, 180}// third raw of pixel value
        };
// apply threshold filter
        for (int i = 0; i < 3; i++) { // loop for rows
            for (int j = 0; j < 3; j++) {// loop for columns
            // checking pixel value
                if (pixels[i][j] < 100) { // if pixel value is less than 100
                    pixels[i][j] = 0; // change pixel value to 0
                } else {// if pixel value is greater or wqual to 100 
                    pixels[i][j] = 255;// change pixel value to 255
                }
            }
        }

        int[] flattened = new int[9]; // draw 3*3 matrix
        int counter = 0;// variable uses to track the index of the 1 d array 

        for (int i = 0; i < 3; i++) {// loops to traverse rowa
            for (int j = 0; j < 3; j++) {// loop to traverse columns 
                flattened[counter] = pixels[i][j]; // store pixel value into the 1D array 
                counter = counter + 1;//  move to the next  index
            }
        }
// loop for print the elemnts in 1D array 
        for (int i = 0; i < 9; i++) {
            System.out.print(flattened[i] + " ");// print each element in the array
        }
    }
}
