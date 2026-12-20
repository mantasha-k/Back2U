package com.back2u;

import javax.swing.JFrame;

import javax.swing.JPanel;

public class Main {
    public static void main(String[] args) {

        JFrame frame=new JFrame("Back2U");

        frame.setSize(800, 500);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        frame.add(panel); 

        frame.setVisible(true);
        
    }
}

