package com.back2u;

import javax.swing.JFrame;

import javax.swing.JPanel;

import com.back2u.model.Item;
import com.back2u.model.Report;

import com.back2u.model.Claim;
import com.back2u.model.ClaimStatus;

public class Main {
    public static void main(String[] args) {

        JFrame frame=new JFrame("Back2U");

        frame.setSize(800, 500);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        frame.add(panel); 
        
        //objects of Report and Item
        Report r= new Report(101, "Lost wallet", "Black leather wallet", "College Library", "22-12-2026", "LOST");
        Item i= new Item(201, "Wallet", "Accessories", "Black leather wallet with a silver zip");

        // 1. Explicit toString() call:
        // We manually call toString() and store the returned String in a variable.
        String returnedReport = r.toString();
        System.out.println(returnedReport);

        // 2. Implicit toString() call:
        // When an object is passed to System.out.println(),
        // Java automatically calls its toString() method internally.
        // Therefore, we don't need to write i.toString() explicitly.
        System.out.println(i);

        r.setLocation("Mess");
        i.setItemId(731);

        System.out.println(r.getLocation());
        System.out.println(i.getItemId());

        //session-4
        Claim c = new Claim(
        301,
        101,
        "Meera",
        "I can identify the wallet's contents",
        ClaimStatus.PENDING);

        System.out.println(c);

        c.setClaimStatus(ClaimStatus.APPROVED);
        System.out.println(c.getClaimStatus());
        
        frame.setVisible(true);
    }    
}

