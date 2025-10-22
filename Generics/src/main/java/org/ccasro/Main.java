package org.ccasro;

public class Main {
    public static void main(String[] args) {
        Generic g = new Generic();
        SmartPhone sp = new SmartPhone("POCO");

        g.phoneMethod(sp);
        g.smartphoneMethod(sp);
    }
}