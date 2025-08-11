package ru.smirnovkirill.chapternineteen;

import javax.sound.midi.Soundbank;

public class StringConversions {
    public static void main(String[] args) {
        int num = 19648;
        System.out.println(num + " в двоичном форме: " + Integer.toBinaryString(num));
        System.out.println(num + " в восьмеричной форме: " + Integer.toOctalString(num));
        System.out.println(num + " в шестнадцатеричной форме: " + Integer.toHexString(num));
    }
}
