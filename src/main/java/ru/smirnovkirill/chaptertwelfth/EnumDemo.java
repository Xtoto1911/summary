package ru.smirnovkirill.chaptertwelfth;


public class EnumDemo {
    public static void main(String[] args) {
        Apple ap = Apple.RED_DEL;
        System.out.println("Значение ap: " + ap);
        System.out.println();
        ap = Apple.GOLDEN_DEL;
        if (ap == Apple.GOLDEN_DEL) {
            System.out.println("ap собержит GoldenDel. \n");
        }
        switch (ap) {
            case JONATHAN:
                System.out.println("Яблоки сотра Jonathan имеют красный цвет.");
                break;
            case GOLDEN_DEL:
                System.out.println("Яблоки сорта golden delicious имеют желтый цвет.");
                break;
            case RED_DEL:
                System.out.println("Яблоки сорта red delicious имеют красный цвет");
                break;
            case WINESAP:
                System.out.println("Яблоки сорта Winesap имеют красный цвет.");
                break;
            case CORTLAND:
                System.out.println("Яблоки сорта Cortland имеют красный цвет.");
                break;

        }
    }
}
