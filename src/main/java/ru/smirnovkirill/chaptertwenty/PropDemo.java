package ru.smirnovkirill.chaptertwenty;

import java.util.Objects;
import java.util.Properties;
import java.util.Set;

public class PropDemo {
    public static void main(String[] args) {
        Properties capitals = new Properties();
        capitals.setProperty("Иллинойс", "Спрингфилд");
        capitals.setProperty("Миссури", "Джефферсон_Сити");
        capitals.setProperty("Вашингтон", "Олимпия");
        capitals.setProperty("Калифорния", "Сакраменто");
        capitals.setProperty("Индиана", "Индианаполис");

        Set<?> states = capitals.keySet();

        for(Object name : states)  {
            System.out.println("Столица штата " + name + " - " + capitals.getProperty((String) name) + ".");
        }

        String str = capitals.getProperty("Флорида", "Не найдена");
        System.out.println("Столица штата Флорида - " + str + ".");
    }
}
