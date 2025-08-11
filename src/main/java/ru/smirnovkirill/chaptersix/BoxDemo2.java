package ru.smirnovkirill.chaptersix;

public class BoxDemo2 {
    public static void main(String[] args) {
        Box box = new Box();
        Box box2 = new Box();
        double vol;
        box.width = 10;
        box.height = 20;
        box.depth = 15;

        box2.width = 3;
        box2.height = 6;
        box2.depth = 9;

        vol = box.width * box.height * box.depth;
        System.out.println("V = " + vol);

        vol = box2.width * box2.height * box2.depth;
        System.out.println("V = " + vol);
    }
}
