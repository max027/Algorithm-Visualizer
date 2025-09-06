package com.saurabh;

import java.util.Scanner;

public class SelectionSort {
    public static void sort(int[] array, Scanner scanner){
        System.out.println("\n┌─────────────────────┐");
        System.out.println("│  SELECTION SORT     │");
        System.out.println("└─────────────────────┘");
        Main.printArray("Starting array");
        System.out.print("► Press Enter to begin...");
        scanner.nextLine();

        int n = array.length;

        for (int i = 0; i < n - 1; i++) {
            System.out.println("\n📋 Step " + (i + 1) + " - Finding minimum from position " + i + " onwards:");
            int minIndex = i;

            // Find minimum element
            for (int j = i + 1; j < n; j++) {
                System.out.println("  🔍 Checking if " + array[j] + " < " + array[minIndex] + " (current min)");
                System.out.print("► Press Enter to continue...");
                scanner.nextLine();

                if (array[j] < array[minIndex]) {
                    minIndex = j;
                    System.out.println("  ⭐ New minimum found: " + array[minIndex]);
                }
            }

            // Swap if needed
            System.out.println("  📍 Minimum element in remaining array: " + array[minIndex]);
            if (minIndex != i) {
                System.out.println("  🔄 Swapping " + array[i] + " with " + array[minIndex]);
                System.out.print("► Press Enter to perform swap...");
                scanner.nextLine();

                int temp = array[i];
                array[i] = array[minIndex];
                array[minIndex] = temp;
                Main.printArray("  Array after swap");
            } else {
                System.out.println("  ✓ No swap needed, " + array[i] + " is already in correct position");
            }

            System.out.print("✅ Step " + (i + 1) + " complete. Press Enter to continue...");
            scanner.nextLine();
        }

        System.out.println("\n🏆 SORTING COMPLETE!");
        Main.printArray("Final sorted array");
    }
}
