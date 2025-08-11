package ru.smirnovkirill.chapertwentyone;

import java.util.TimerTask;

public class MyTimerTask extends TimerTask {
    @Override
    public void run() {
        System.out.println("Выполняется задача таймера.");
    }
}
