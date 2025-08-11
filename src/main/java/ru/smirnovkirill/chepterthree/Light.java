package ru.smirnovkirill.chepterthree;

public class Light {
    public static void main(String[] args) {
        int lightspeed = 186000;
        long days = 1000;
        long second = days * 24 * 60 * 60;
        long distance = lightspeed * second;
        System.out.print("За " + days);
        System.out.print(" дней свет пройдет около ");
        System.out.print(distance + " миль.");
    }
}
