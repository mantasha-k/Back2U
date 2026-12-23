// package com.back2u;

import javax.swing.JFrame;
//import package.subpackage.Class
import javax.swing.JPanel;

public class code1 {
    public static void main(String[] args) {
        //System.out.println("Welcome to Back2U!");

        //JFrame is the main application window
        //JFrame frame=new JFrame("Back2U");

        //or if u want to use setTitle() seperately
        JFrame frame=new JFrame();
        frame.setTitle("Back2U");

        frame.setSize(800, 500);//width, height

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//Static var declared inside the JFrame class.//syntax: ClassName.static_var
        //Terminates the application.

        //frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);//Closes and disposes of that window, but doesn't necessarily terminate the application.--> didnt und
        //frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);//Hides the window but doesn't destroy it.--> terminal pe new line nhi aayi upon clicking cross
        //frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        frame.setLocationRelativeTo(null);//Sets the position of the window relative to another component.....here we have passed null that means there is no reference component, so Java centres the window on the screen
        
        JPanel panel = new JPanel();//Container for organising components
        frame.add(panel); 

        frame.setVisible(true);
    }
}

