
package za.ac.cput;

import javax.swing.JFrame;

public class RunPrac5 {

       public static void main(String[] args) {
        Prac5 myApp = new Prac5();

        // Method to enable you to close frame
        myApp.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Size of frame
        myApp.setSize(800, 500);

        // Frame is invisible by default, method to make it visible.
        myApp.setVisible(true);
        
    }// end of main
    
}// end of class
