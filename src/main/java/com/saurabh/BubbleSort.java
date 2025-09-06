package com.saurabh;

import java.util.Scanner;

public class BubbleSort {
    public static void sort(int[] array, Scanner scanner) {
        System.out.println("\n┌─────────────────────┐");
        System.out.println("│    BUBBLE SORT      │");
        System.out.println("└─────────────────────┘");
        Main.printArray("Starting array");
        System.out.print("► Press Enter to begin...");
        scanner.nextLine();

        int n = array.length;

        for (int i = 0; i < n - 1; i++) {
            System.out.println("\n📋 Pass " + (i + 1) + ":");
            boolean swapped = false;

            for (int j = 0; j < n - i - 1; j++) {
                System.out.println("  🔍 Comparing " + array[j] + " and " + array[j + 1]);
                System.out.print("► Press Enter to continue...");
                scanner.nextLine();

                if (array[j] > array[j + 1]) {
                    // Swap
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    swapped = true;
                    System.out.println("  🔄 Swapped!");
                    Main.printArray("  Array now");
                } else {
                    System.out.println("  ✓ No swap needed");
                }
                System.out.print("► Press Enter for next comparison...");
                scanner.nextLine();
            }

            if (!swapped) {
                System.out.println("🎉 Array is sorted!");
                break;
            }
            System.out.print("✅ Pass " + (i + 1) + " complete. Press Enter for next pass...");
            scanner.nextLine();
        }

        System.out.println("\n🏆 SORTING COMPLETE!");
        Main.printArray("Final sorted array");
    }

}
