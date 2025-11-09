/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.weeek11;

interface Bike {
    void offer();

    default void details() {
        System.out.println("Bike Details: Sporty and fast.");
    }
}

interface Scooty {
    void offer();

    default void details() {
        System.out.println("Scooty Details: Light and convenient.");
    }
}

class BuySomething implements Bike, Scooty {
    public void offer() {
        System.out.println("Best Offer: 20% discount on all two-wheelers!");
    }

    public void details() {
        Bike.super.details();
        Scooty.super.details();
    }
}

public class Q1103 {
    public static void main(String[] args) {
        BuySomething buy = new BuySomething();
        buy.offer();
        buy.details();
    }
}
