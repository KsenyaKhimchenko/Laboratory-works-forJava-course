
package lab_8;

import java.util.SplittableRandom;
import java.util.concurrent.*;

public class ParallelMonteCarloPi {

    private static final long ITERATIONS = 1_000_000_000L;
    private static final long SEED = 42;
    private static final int BLOCKS = 1000;

    // Обчислення кількості точок усередині кола
    private static long calculate(int threadId, int threads) {

        long inside = 0;
        long blockSize = ITERATIONS / BLOCKS;

        for (int block = threadId;
             block < BLOCKS;
             block += threads) {

            SplittableRandom random =
                    new SplittableRandom(SEED + block);

            for (long i = 0; i < blockSize; i++) {

                double x = random.nextDouble();
                double y = random.nextDouble();

                if (x * x + y * y <= 1) {
                    inside++;
                }
            }
        }

        return inside;
    }

    public static void main(String[] args) {

        if (args.length != 1) {
            System.out.println(
                    "Usage: java lab_8.ParallelMonteCarloPi <threads>");
            return;
        }

        try {

            int threads = Integer.parseInt(args[0]);

            if (threads <= 0) {
                System.out.println("Invalid number of threads!");
                return;
            }

            ExecutorService executor =
                    Executors.newFixedThreadPool(threads);

            long startTime = System.nanoTime();

            try {

                Future<?>[] results = new Future<?>[threads];

                // Запуск паралельних задач
                for (int i = 0; i < threads; i++) {

                    final int threadId = i;

                    results[i] = executor.submit(
                            () -> calculate(threadId, threads)
                    );
                }

                // Об'єднання результатів потоків
                long totalInside = 0;

                for (Future<?> result : results) {
                    totalInside += (Long) result.get();
                }

                // Обчислення числа Пі
                double pi = 4.0 * totalInside / ITERATIONS;

                long endTime = System.nanoTime();

                double time =
                        (endTime - startTime) / 1_000_000.0;

                // Виведення результатів
                System.out.printf("PI is %.5f%n", pi);
                System.out.println("THREADS " + threads);
                System.out.printf("ITERATIONS %,d%n", ITERATIONS);
                System.out.printf("TIME %.2fms%n", time);

            } finally {

                executor.shutdown();
            }

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}
