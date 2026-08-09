package com.mycompany.w11_automatedtestingdemo;

public class Illegal extends Exception {
    String reason;

    public Illegal(String reason) {
        this.reason = reason;
    }
}