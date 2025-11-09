/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.weeek11;

interface Account {
    void deposit();
    void withdraw();

    static void aboutBank() {
        System.out.println("Welcome to ABC Bank - Your trusted financial partner.");
    }
}

class Saving implements Account {

    public void deposit() {
        System.out.println("Deposit in Saving Account.");
    }

    public void withdraw() {
        System.out.println("Withdraw from Saving Account.");
    }
}

class Current implements Account {

    public void deposit() {
        System.out.println("Deposit in Current Account.");
    }

    public void withdraw() {
        System.out.println("Withdraw from Current Account.");
    }
}

public class Q1101 {
    public static void main(String[] args) {
        Saving s = new Saving();
        Current c = new Current();

        s.deposit();
        s.withdraw();

        c.deposit();
        c.withdraw();

        Account.aboutBank();
    }
}

