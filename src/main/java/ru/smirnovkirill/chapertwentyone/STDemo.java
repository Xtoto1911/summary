package ru.smirnovkirill.chapertwentyone;

import java.util.StringTokenizer;

public class STDemo {
    static String in = "title=Java: The Compete Reference;" +
            "autor=Schild;" +
            "publisher=McGraw Hill;" +
            "copyright=2022";

    public static void main(String[] args) {
        StringTokenizer st = new StringTokenizer(in, "=;");

        while (st.hasMoreTokens()) {
            String key = st.nextToken();
            String val = st.nextToken();
            System.out.println(key + "\t" + val);
        }
    }
}
