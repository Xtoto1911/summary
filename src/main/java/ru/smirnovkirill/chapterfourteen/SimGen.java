package ru.smirnovkirill.chapterfourteen;

public class SimGen {
    public static void main(String[] args) {
        TwoGen<Integer, String> tgObj = new TwoGen<>(88,"Test");

        tgObj.showTypes();

        int v = tgObj.getOb1();
        System.out.println(v);
        System.out.println();

        System.out.println(tgObj.getOb2());
    }
}
