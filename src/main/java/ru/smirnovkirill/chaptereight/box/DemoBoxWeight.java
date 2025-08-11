package ru.smirnovkirill.chaptereight.box;

public class DemoBoxWeight {
    public static void main(String[] args) {
        BoxWeight boxWeight = new BoxWeight(10,20,15,34.3);
        BoxWeight boxWeight2 = new BoxWeight(2,3,4,0.076);

        double vol;

        vol = boxWeight.volume();
    }
}
