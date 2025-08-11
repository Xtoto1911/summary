package ru.smirnovkirill.chaptersix;

public class Box {
    double width;
    double height;
    double depth;

    public Box() {
        System.out.println("Конструктор");
        width = 10;
        height = 10;
        depth = 10;
    }

    public double volume() {
        double vol = (width * height * depth);
        System.out.println("V=" + vol);
        return vol;
    }

    public void setDim(double w, double h, double d) {
        width = w;
        height = h;
        depth = d;
    }
}
