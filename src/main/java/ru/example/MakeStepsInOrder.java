package ru.example;

public class MakeStepsInOrder {

    private static final Object LOCK = new Object();
    private static int currentLegNumber = 0;
    private static final int maxLegNumber = 40;

    public static class RobotFoot implements Runnable {
        private final int number;
        public RobotFoot(int number) {
            this.number = number;
        }
        // Задача: переписать метод makeStep так, чтобы
        // "ноги" робота ходили по порядку.
        // Без синхронизации это не гарантируется.
        public void makeStep() throws InterruptedException {
            synchronized (LOCK) {
                while (currentLegNumber != number) {
                    LOCK.wait();
                }
                System.out.println("Make step by leg: " + number);
                currentLegNumber = (currentLegNumber + 1) % maxLegNumber;
                LOCK.notifyAll();
            }
        }
        @Override
        public void run() {
            while (!Thread.currentThread().isInterrupted()) {
                try {
                    makeStep();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
    }
}
