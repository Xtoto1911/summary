package ru.smirnovkirill.chapternineteen;

public class NewThread extends  Thread{
    boolean suspendFlag;

    NewThread(String threadname, ThreadGroup thOb) {
        super(thOb, threadname);
        System.out.println("Новый поток: " + this);
        suspendFlag = false;
    }

    public void run() {
        try {
            for (int i = 5; i > 0; --i) {
                System.out.println(getName() + ": " + i);
                Thread.sleep(1000);
                synchronized (this){
                    while (suspendFlag){
                        wait();
                    }
                }
            }
        } catch(InterruptedException e) {
            System.out.println("Исключение в " + getName());
        }
        System.out.println(getName() + " завершает работу");
    }

    synchronized void mysuspend() {
        suspendFlag = true;
    }

    synchronized void myresume() {
        suspendFlag = false;
        notify();
    }
}
