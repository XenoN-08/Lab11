package task3;

import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.atomic.AtomicInteger;

// Параллельная обработка матрицы в 3 этапа с использованием CyclicBarrier
public class MatrixProcessor {
    private static final int ROWS = 9;
    private static final int COLS = 3;
    private static int[][] matrix = new int[ROWS][COLS];

    public static void main(String[] args) {
        // Заполнение матрицы числами 1..27
        int val = 1;
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                matrix[i][j] = val++;
            }
        }

        AtomicInteger stage = new AtomicInteger(0);
        CyclicBarrier barrier = new CyclicBarrier(3, () -> {
            // barrier action — вывод этапа и матрицы
            int s = stage.incrementAndGet();
            System.out.println("=== Этап " + s + " завершён ===");
            printMatrix();
        });

        // Каждый поток обрабатывает по 3 строки: 0-2, 3-5, 6-8
        for (int t = 0; t < 3; t++) {
            final int threadId = t;
            new Thread(() -> {
                int startRow = threadId * 3;
                int endRow = startRow + 3; // не включительно
                try {
                    // Этап 1: умножение на 2
                    System.out.println("Поток-" + (threadId+1) + ": Выполняет этап 1 (строки " + startRow + "-" + (endRow-1) + ")");
                    for (int i = startRow; i < endRow; i++) {
                        for (int j = 0; j < COLS; j++) {
                            matrix[i][j] *= 2;
                        }
                    }
                    barrier.await();

                    // Этап 2: прибавление 10
                    System.out.println("Поток-" + (threadId+1) + ": Выполняет этап 2 (строки " + startRow + "-" + (endRow-1) + ")");
                    for (int i = startRow; i < endRow; i++) {
                        for (int j = 0; j < COLS; j++) {
                            matrix[i][j] += 10;
                        }
                    }
                    barrier.await();

                    // Этап 3: деление на 3 (целочисленное)
                    System.out.println("Поток-" + (threadId+1) + ": Выполняет этап 3 (строки " + startRow + "-" + (endRow-1) + ")");
                    for (int i = startRow; i < endRow; i++) {
                        for (int j = 0; j < COLS; j++) {
                            matrix[i][j] /= 3;
                        }
                    }
                    barrier.await();

                } catch (InterruptedException e) {
                    System.out.println("Поток-" + (threadId+1) + ": Прерван");
                    Thread.currentThread().interrupt();
                } catch (BrokenBarrierException e) {
                    System.out.println("Поток-" + (threadId+1) + ": Барьер сломан");
                }
            }, "Worker-" + (t+1)).start();
        }
    }

    // Синхронизированный вывод матрицы
    private static synchronized void printMatrix() {
        System.out.println("Матрица:");
        for (int i = 0; i < ROWS; i++) {
            System.out.print("[");
            for (int j = 0; j < COLS; j++) {
                System.out.print(matrix[i][j] + (j < COLS-1 ? ", " : ""));
            }
            System.out.println("]");
        }
        System.out.println();
    }
}