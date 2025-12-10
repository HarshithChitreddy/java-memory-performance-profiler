import java.util.LinkedList;
import java.util.Random;
import java.util.TreeSet;

public class Memory {
    private static volatile long runningTotalVolatile; // Declare volatile variable at class level

    public static void main(String[] args) {
        if (args.length != 3) {
            System.out.println("Usage: java Memory <size> <experiments> <seed>");
            return;
        }

        int size = Integer.parseInt(args[0]);
        int experiments = Integer.parseInt(args[1]);
        int seed = Integer.parseInt(args[2]);

        // JVM warm-up
        warmUp();

        // Task 1: Volatile Keyword Impact
        System.gc();
        task1(size, experiments);

        // Task 2: Array Access Times
        System.gc();
        task2(size, experiments, seed);

        // Task 3: Data Structure Access Times
        System.gc();
        task3(size, experiments, seed);
    }

    // Warms up the JVM to reach steady state performance
    private static void warmUp() {
        for (int i = 0; i < 20000000; i++) {
            Math.sqrt(i);
        }
    }

    private static void task1(int size, int experiments) {
        long totalTimeRegular = 0;
        long totalTimeVolatile = 0;
        long averageRegularSum = 0;
        long averageVolatileSum = 0;

        for (int exp = 0; exp < experiments; exp++) {
            long startTime = System.nanoTime();
            long runningTotalRegular = 0;
            for (int i = 0; i < size; i++) {
                if (i % 2 == 0) runningTotalRegular += i;
                else runningTotalRegular -= i;
            }
            long endTime = System.nanoTime();
            totalTimeRegular += (endTime - startTime);
            averageRegularSum += runningTotalRegular;

            startTime = System.nanoTime();
            runningTotalVolatile = 0;
            for (int i = 0; i < size; i++) {
                if (i % 2 == 0) runningTotalVolatile += i;
                else runningTotalVolatile -= i;
            }
            endTime = System.nanoTime();
            totalTimeVolatile += (endTime - startTime);
            averageVolatileSum += runningTotalVolatile;
        }

        System.out.println("Task 1");
        System.out.printf("Regular: %.5f seconds\n", totalTimeRegular / experiments / 1e9);
        System.out.printf("Volatile: %.5f seconds\n", totalTimeVolatile / experiments / 1e9);
        System.out.printf("Avg regular sum: %.2f\n", (double) averageRegularSum / experiments);
        System.out.printf("Avg volatile sum: %.2f\n", (double) averageVolatileSum / experiments);
    }

    private static void task2(int size, int experiments, int seed) {
        Integer[] array = new Integer[size];
        Random random = new Random(seed);
        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt();
        }
        int firstTenPercent = size / 10;
        double totalSum = 0.0;
        long totalTimeAccessKnown = 0;
        long totalTimeAccessRandom = 0;

        for (int exp = 0; exp < experiments; exp++) {
            long startTime, endTime;

            // Access the first 10% of the array
            double sumKnown = 0.0;
            startTime = System.nanoTime();
            for (int i = 0; i < firstTenPercent; i++) {
                sumKnown += array[i];
            }
            endTime = System.nanoTime();
            totalTimeAccessKnown += (endTime - startTime);

            // Access a random element in the last 10% of the array
            int randomIndex = size - random.nextInt(firstTenPercent);
            startTime = System.nanoTime();
            double sumRandom = array[randomIndex];
            endTime = System.nanoTime();
            totalTimeAccessRandom += (endTime - startTime);

            totalSum += (sumKnown + sumRandom);
        }

        System.out.println("Task 2");
        System.out.printf("Avg time to access known element: %.2f nanoseconds\n", (double) totalTimeAccessKnown / (experiments * firstTenPercent));
        System.out.printf("Avg time to access random element: %.2f nanoseconds\n", (double) totalTimeAccessRandom / experiments);
        System.out.printf("Sum: %.2f\n", totalSum / experiments);
    }

    private static void task3(int size, int experiments, int seed) {
        Random random = new Random(seed);

        // Process TreeSet
        long totalTimeTreeSet = runTreeSetTests(size, experiments, random);

        // Suggest GC
        System.gc();

        // Process LinkedList
        long totalTimeLinkedList = runLinkedListTests(size, experiments, random);

        System.out.println("Task 3");
        System.out.printf("Avg time to find in set: %.2f nanoseconds\n", (double) totalTimeTreeSet / experiments);
        System.out.printf("Avg time to find in list: %.2f nanoseconds\n", (double) totalTimeLinkedList / experiments);
    }

    private static long runTreeSetTests(int size, int experiments, Random random) {
        long totalTimeTreeSet = 0;
        TreeSet<Integer> treeSet = new TreeSet<>();
        for (int i = 0; i < size; i++) {
            treeSet.add(i);
        }
        for (int exp = 0; exp < experiments; exp++) {
            int number = random.nextInt(size);
            long startTime = System.nanoTime();
            treeSet.contains(number);
            long endTime = System.nanoTime();
            totalTimeTreeSet += (endTime - startTime);
        }
        treeSet.clear(); // Help GC
        return totalTimeTreeSet;
    }

    private static long runLinkedListTests(int size, int experiments, Random random) {
        long totalTimeLinkedList = 0;
        LinkedList<Integer> linkedList = new LinkedList<>();
        for (int i = 0; i < size; i++) {
            linkedList.add(i);
        }
        for (int exp = 0; exp < experiments; exp++) {
            int number = random.nextInt(size);
            long startTime = System.nanoTime();
            linkedList.contains(number);
            long endTime = System.nanoTime();
            totalTimeLinkedList += (endTime - startTime);
        }
        linkedList.clear(); // Help GC
        return totalTimeLinkedList;
    }
}