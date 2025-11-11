package task1;

import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadLocalRandom;

// Простая реализация управления принтерами
public class PrinterManager {
    private static final int PRINTERS = 3;
    private static final int EMPLOYEES = 7;

    public static void main(String[] args) {
        Semaphore semaphore = new Semaphore(PRINTERS);

        for (int i = 1; i <= EMPLOYEES; i++) {
            final int id = i;
            new Thread(() -> {
                System.out.println("Сотрудник-" + id + ": Ожидает доступа к принтеру...");
                try {
                    semaphore.acquire(); // получить разрешение
                    try {
                        System.out.println("Сотрудник-" + id + ": Начинает печать");
                        // Печать занимает 1-3 секунды
                        int time = ThreadLocalRandom.current().nextInt(1, 4);
                        Thread.sleep(time * 1000L);
                        System.out.println("Сотрудник-" + id + ": Завершил печать (время " + time + " с)");
                    } finally {
                        semaphore.release(); // обязательно освободить в finally
                    }
                } catch (InterruptedException e) {
                    // Обрабатывать прерывание — печать отменена
                    System.out.println("Сотрудник-" + id + ": Прерван");
                    Thread.currentThread().interrupt();
                }
            }, "Employee-" + i).start();
        }
    }
}