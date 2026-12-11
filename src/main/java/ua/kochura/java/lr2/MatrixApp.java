package ua.kochura.java.lr2;

import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class MatrixApp {
    private static final int MAX_SIZE = 20;
    private static final int RANDOM_MIN = 1;
    private static final int RANDOM_MAX = 100;

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int rows = readInt(scanner, "Rows (1–20): ", 1, MAX_SIZE);
            int cols = readInt(scanner, "Columns (1–20): ", 1, MAX_SIZE);
            int mode = readInt(scanner, "1 = manual, 2 = random: ", 1, 2);
            int[][] matrix = new int[rows][cols];
            fill(matrix, scanner, mode == 2);
            for (int[] row : matrix) {
                System.out.println(Arrays.toString(row));
            }
            printStatistics(matrix);
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
    }

    private static int readInt(Scanner scanner, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNext()) {
                throw new IllegalStateException("Input ended.");
            }
            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                if (value >= min && value <= max) {
                    return value;
                }
            } else {
                scanner.next();
            }
            System.out.printf("Enter an integer from %d to %d.%n", min, max);
        }
    }

    private static void fill(int[][] matrix, Scanner scanner, boolean random) {
        for (int r = 0; r < matrix.length; r++) {
            for (int c = 0; c < matrix[r].length; c++) {
                matrix[r][c] = random
                        ? ThreadLocalRandom.current().nextInt(RANDOM_MIN, RANDOM_MAX + 1)
                        : readInt(scanner, "a[" + r + "][" + c + "]: ",
                                  Integer.MIN_VALUE, Integer.MAX_VALUE);
            }
        }
    }

    private static void printStatistics(int[][] matrix) {
        int min = matrix[0][0];
        int max = min;
        int count = 0;
        long sum = 0;
        double logSum = 0;
        for (int[] row : matrix) {
            for (int value : row) {
                min = Math.min(min, value);
                max = Math.max(max, value);
                sum += value;
                count++;
                if (value > 0) {
                    logSum += Math.log(value);
                }
            }
        }
        System.out.printf(Locale.ROOT, "Min: %d%nMax: %d%nMean: %.4f%n",
                          min, max, (double) sum / count);
        if (min < 0) {
            System.out.println("Geometric mean: undefined for negative values.");
        } else {
            double geometric = min == 0 ? 0 : Math.exp(logSum / count);
            System.out.printf(Locale.ROOT, "Geometric mean: %.4f%n", geometric);
        }
    }
}
