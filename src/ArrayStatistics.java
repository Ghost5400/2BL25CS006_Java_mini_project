import java.util.Arrays;
import java.util.Scanner;

/**
 * Micro-Project No. 8 : Array Statistics & Search
 * Computes min, max, mean, median and mode of an integer array and
 * searches for a value using linear search and binary search,
 * reporting the position found and the number of comparisons made.
 */
class ArrayStats {
    private final int[] data;      // original array (order kept)
    private final int[] sorted;    // sorted copy used by median and binary search

    ArrayStats(int[] values) {
        data = Arrays.copyOf(values, values.length);
        sorted = Arrays.copyOf(values, values.length);
        bubbleSort(sorted);
    }

    private static void bubbleSort(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < a.length - 1 - i; j++) {
                if (a[j] > a[j + 1]) {
                    int t = a[j]; a[j] = a[j + 1]; a[j + 1] = t;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }

    int min() {
        int m = data[0];
        for (int v : data) if (v < m) m = v;
        return m;
    }

    int max() {
        int m = data[0];
        for (int v : data) if (v > m) m = v;
        return m;
    }

    double mean() {
        long sum = 0;
        for (int v : data) sum += v;
        return (double) sum / data.length;
    }

    double median() {
        int n = sorted.length;
        if (n % 2 == 1) return sorted[n / 2];
        return (sorted[n / 2 - 1] + sorted[n / 2]) / 2.0;
    }

    /** Returns the mode, or null when every value occurs only once. */
    String mode() {
        int bestCount = 1;
        StringBuilder modes = new StringBuilder();
        int i = 0;
        while (i < sorted.length) {
            int j = i;
            while (j < sorted.length && sorted[j] == sorted[i]) j++;
            int count = j - i;
            if (count > bestCount) {
                bestCount = count;
                modes.setLength(0);
                modes.append(sorted[i]);
            } else if (count == bestCount && count > 1) {
                modes.append(", ").append(sorted[i]);
            }
            i = j;
        }
        return bestCount == 1 ? null : modes + " (occurs " + bestCount + " times)";
    }

    /** Linear search on the original array. result[0] = index (-1 if absent), result[1] = comparisons. */
    int[] linearSearch(int key) {
        int comparisons = 0;
        for (int i = 0; i < data.length; i++) {
            comparisons++;
            if (data[i] == key) return new int[]{i, comparisons};
        }
        return new int[]{-1, comparisons};
    }

    /** Binary search on the sorted copy. result[0] = index (-1 if absent), result[1] = comparisons. */
    int[] binarySearch(int key) {
        int low = 0, high = sorted.length - 1, comparisons = 0;
        while (low <= high) {
            int mid = (low + high) / 2;
            comparisons++;
            if (sorted[mid] == key) return new int[]{mid, comparisons};
            if (sorted[mid] < key) low = mid + 1;
            else high = mid - 1;
        }
        return new int[]{-1, comparisons};
    }

    String original() { return Arrays.toString(data); }
    String sortedView() { return Arrays.toString(sorted); }
}

public class ArrayStatistics {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        while (n <= 0) {
            System.out.print("Size must be positive. Enter again: ");
            n = sc.nextInt();
        }

        int[] arr = new int[n];
        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        ArrayStats stats = new ArrayStats(arr);
        System.out.println("\nOriginal array : " + stats.original());
        System.out.println("Sorted array   : " + stats.sortedView());
        System.out.println("\n----- STATISTICS -----");
        System.out.println("Minimum : " + stats.min());
        System.out.println("Maximum : " + stats.max());
        System.out.printf("Mean    : %.2f%n", stats.mean());
        System.out.printf("Median  : %.2f%n", stats.median());
        String mode = stats.mode();
        System.out.println("Mode    : " + (mode == null ? "No mode (all values are unique)" : mode));

        int choice;
        do {
            System.out.println("\n----- SEARCH MENU -----");
            System.out.println("1. Search for a value");
            System.out.println("2. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter value to search: ");
                    int key = sc.nextInt();
                    int[] lin = stats.linearSearch(key);
                    int[] bin = stats.binarySearch(key);
                    if (lin[0] == -1)
                        System.out.println("Linear Search : " + key + " not found, comparisons = " + lin[1]);
                    else
                        System.out.println("Linear Search : found at position " + (lin[0] + 1)
                                + " of original array, comparisons = " + lin[1]);
                    if (bin[0] == -1)
                        System.out.println("Binary Search : " + key + " not found, comparisons = " + bin[1]);
                    else
                        System.out.println("Binary Search : found at position " + (bin[0] + 1)
                                + " of sorted array, comparisons = " + bin[1]);
                    break;
                case 2:
                    System.out.println("Exiting program. Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1 or 2.");
            }
        } while (choice != 2);
        sc.close();
    }
}
