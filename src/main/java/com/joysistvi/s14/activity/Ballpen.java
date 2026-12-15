package com.joysistvi.s14.activity;

public class Ballpen extends pen {

    // size ng tip
    private double pointSize;

    public Ballpen(String brand, String color, double weightInGrams, double pointSize) {
        setPointSize(brand, color, weightInGrams);
        this.pointSize = pointSize;
    }

    public double getPointSize() {
        return pointSize;
    }

    public void setPointSize(double pointSize) {
        this.pointSize = pointSize;
    }

    @Override
    public void write() {
        System.out.println("Writing smoothly with a ballpen.");
    }

    @Override
    public String toString() {
        return "Type: Ballpen\n" +
                super.toString() +
                "\nPoint Size: " + pointSize;
    }
}