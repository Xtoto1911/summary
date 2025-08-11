package ru.smirnovkirill.chapterfourteen;

public class GenDemo {
    public static void main(String[] args) {
        Gen<Integer> iOb;

        iOb = new Gen<>(88);

        iOb.showType();

        int v = iOb.getOb();
        System.out.println(v);
        System.out.println();

        Gen<String> srtOb = new Gen<>("Текста какой-то");

        srtOb.showType();

        String str = srtOb.getOb();
        System.out.println(str);
    }
}
