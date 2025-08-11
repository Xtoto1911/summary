package ru.smirnovkirill.chaptersix;

public class BoxDemo {
    public static void main(String[] args) {
        Box box = new Box();
        double vol;
        box.width = 10;
        box.height = 20;
        box.depth = 15;

        vol = box.width * box.height * box.depth;

        System.out.println("V = " + vol);
    }
}
