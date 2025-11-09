





/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.weeek11;

interface Printer {
    void connect();

    default void details() {
        System.out.println("Printer: High-speed printing available.");
    }
}

interface Scanner {
    void connect();

    default void details() {
        System.out.println("Scanner: High-resolution scanning.");
    }
}

class MultiFunctionMachine implements Printer, Scanner {
   
    public void connect() {
        System.out.println("Connected to MultiFunctionMachine.");
    }

    public void details() {
        Printer.super.details();
        Scanner.super.details();
    }
}

public class Q1104 {
    public static void main(String[] args) {
        MultiFunctionMachine mfm = new MultiFunctionMachine();
        mfm.connect();
        mfm.details();
    }
}
