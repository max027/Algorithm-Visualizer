package com.saurabh;

import java.util.Scanner;

public class MergeSort {
    static Scanner scanner =new Scanner(System.in);
    public static void sort(int[] array){
        System.out.println("\n┌─────────────────────┐");
        System.out.println("│    MERGE SORT       │");
        System.out.println("└─────────────────────┘");
        Main.printArray("Starting array");

        System.out.println("\n🎮 Interactive Controls:");
        System.out.println("  • Press ENTER = Next step");
        System.out.println("  • Type 'auto' = Auto mode (fast)");
        System.out.println("  • Type 'skip' = Skip to end");
        System.out.print("\n► Press Enter to begin or type command: ");

        String input = scanner.nextLine().trim().toLowerCase();
        boolean autoMode = input.equals("auto");
        boolean skipMode = input.equals("skip");

        int[] tempArray = new int[array.length];
        mergeSortHelper(array, tempArray, 0, array.length - 1, autoMode, skipMode, 1);

        System.out.println("\n🏆 SORTING COMPLETE!");
        Main.printArray("Final sorted array");
    }
    private static boolean mergeSortHelper(int[] arr, int[] temp, int left, int right, boolean autoMode, boolean skipMode, int depth){
        if (left >= right) return skipMode;

        if (!skipMode) {
            System.out.println("\n" + "  ".repeat(depth) + "🔄 Dividing array from index " + left + " to " + right);
            printSubArray(arr, left, right, "  ".repeat(depth) + "Current subarray");

            if (!autoMode) {
                System.out.print("► Press Enter (or 'auto'/'skip'): ");
                String stepInput = scanner.nextLine().trim().toLowerCase();
                if (stepInput.equals("auto")) autoMode = true;
                if (stepInput.equals("skip")) return true;
            } else {
                try { Thread.sleep(400); } catch (InterruptedException e) {}
            }
        }

        int mid = left + (right - left) / 2;

        // Recursively sort left and right halves
        skipMode = mergeSortHelper(arr, temp, left, mid, autoMode, skipMode, depth + 1);
        if (skipMode) return true;

        skipMode = mergeSortHelper(arr, temp, mid + 1, right, autoMode, skipMode, depth + 1);
        if (skipMode) return true;

        // Merge the sorted halves
        return merge(arr, temp, left, mid, right, autoMode, skipMode, depth);
    }

    private static  boolean merge(int[] arr, int[] temp, int left, int mid, int right, boolean autoMode, boolean skipMode, int depth) {
        if (skipMode) return true;

        System.out.println("\n" + "  ".repeat(depth) + "🔀 Merging subarrays:");
        printSubArray(arr, left, mid, "  ".repeat(depth) + "Left half ");
        printSubArray(arr, mid + 1, right, "  ".repeat(depth) + "Right half");

        if (!autoMode) {
            System.out.print("► Press Enter to start merging (or 'auto'/'skip'): ");
            String stepInput = scanner.nextLine().trim().toLowerCase();
            if (stepInput.equals("auto")) autoMode = true;
            if (stepInput.equals("skip")) return true;
        } else {
            try { Thread.sleep(500); } catch (InterruptedException e) {}
        }

        // Copy elements to temp array
        for (int i = left; i <= right; i++) {
            temp[i] = arr[i];
        }

        int i = left, j = mid + 1, k = left;

        // Merge process
        while (i <= mid && j <= right) {
            if (!skipMode) {
                System.out.println("  ".repeat(depth + 1) + "🔍 Comparing " + temp[i] + " and " + temp[j]);

                if (!autoMode) {
                    System.out.print("► Press Enter (or 'auto'/'skip'): ");
                    String stepInput = scanner.nextLine().trim().toLowerCase();
                    if (stepInput.equals("auto")) autoMode = true;
                    if (stepInput.equals("skip")) { skipMode = true; break; }
                } else {
                    try { Thread.sleep(300); } catch (InterruptedException e) {}
                }
            }

            if (temp[i] <= temp[j]) {
                arr[k] = temp[i];
                if (!skipMode) {
                    System.out.println("  ".repeat(depth + 1) + "✅ Taking " + temp[i] + " from left");
                }
                i++;
            } else {
                arr[k] = temp[j];
                if (!skipMode) {
                    System.out.println("  ".repeat(depth + 1) + "✅ Taking " + temp[j] + " from right");
                }
                j++;
            }
            k++;

            if (!skipMode && !autoMode) {
                printSubArray(arr, left, right, "  ".repeat(depth) + "Merged so far");
            }
        }

        // Copy remaining elements from left subarray
        while (i <= mid) {
            arr[k] = temp[i];
            if (!skipMode) {
                System.out.println("  ".repeat(depth + 1) + "📋 Copying remaining " + temp[i] + " from left");
            }
            i++;
            k++;
        }

        // Copy remaining elements from right subarray
        while (j <= right) {
            arr[k] = temp[j];
            if (!skipMode) {
                System.out.println("  ".repeat(depth + 1) + "📋 Copying remaining " + temp[j] + " from right");
            }
            j++;
            k++;
        }

        if (!skipMode) {
            printSubArray(arr, left, right, "  ".repeat(depth) + "✨ Merged result");
            if (!autoMode) {
                System.out.print("► Press Enter to continue: ");
                String stepInput = scanner.nextLine().trim().toLowerCase();
                if (stepInput.equals("skip")) skipMode = true;
            } else {
                try { Thread.sleep(400); } catch (InterruptedException e) {}
            }
        }
        return skipMode;
    }
    private static void printSubArray(int[] arr, int start, int end, String message) {
        System.out.print(message + ": [");
        for (int i = start; i <= end; i++) {
            System.out.print(arr[i]);
            if (i < end) System.out.print(", ");
        }
        System.out.println("]");
    }
}
