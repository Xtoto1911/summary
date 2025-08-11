package ru.smirnovkirill.chaptersix;

public class BoxDemo3 {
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

        box.volume();
        box2.volume();
    }
}
