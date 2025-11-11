package task2;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadLocalRandom;

// Загрузка данных из 4 источников с использованием CountDownLatch
public class DataLoader {
    private static final String[] SOURCES = {"База данных", "Конфигурация", "Кэш", "API"};

    public static void main(String[] args) {
        CountDownLatch latch = new CountDownLatch(SOURCES.length);

        for (String src : SOURCES) {
            new Thread(() -> {
                System.out.println(src + ": Начинается загрузка...");
                try {
                    int t = ThreadLocalRandom.current().nextInt(1, 5); // 1-4 сек
                    Thread.sleep(t * 1000L);
                    System.out.println(src + ": Загрузка завершена (время " + t + " с)");
                } catch (InterruptedException e) {
                    System.out.println(src + ": Прервано");
                    Thread.currentThread().interrupt();
                } finally {
                    latch.countDown();
                }
            }, src + "-loader").start();
        }

        System.out.println("Главный поток: Ожидание завершения всех загрузок...");
        try {
            latch.await(); // Ждём, пока все источники загрузятся
            System.out.println("Главный поток: Все данные загружены! Приложение запущено.");
        } catch (InterruptedException e) {
            System.out.println("Главный поток: Ожидание прервано");
            Thread.currentThread().interrupt();
        }
    }
}