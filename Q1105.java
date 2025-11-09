/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.weeek11;

interface Device {
    void powerOn();
}

interface SmartDevice extends Device {
    void connectWiFi();
}

class SmartPhone implements SmartDevice {
    public void powerOn() {
        System.out.println("SmartPhone is powering on...");
    }

    public void connectWiFi() {
        System.out.println("SmartPhone connected to WiFi.");
    }
}

public class Q1105 {
    public static void main(String[] args) {
        SmartPhone phone = new SmartPhone();
        phone.powerOn();
        phone.connectWiFi();
    }
}