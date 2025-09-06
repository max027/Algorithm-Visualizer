package com.saurabh;

import java.util.Scanner;

public class Main {
    private static int[] array;
    private static Scanner scanner = new Scanner(System.in);

    public static void printArray(String message) {
        System.out.print(message + ": ");
        for (int num : array) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        System.out.println("╔═══════════════════════════════════╗");
        System.out.println("║   SORTING ALGORITHM VISUALIZER   ║");
        System.out.println("╚═══════════════════════════════════╝");

        while (true) {
            System.out.println("\n┌─────────────────────┐");
            System.out.println("│      MAIN MENU      │");
            System.out.println("└─────────────────────┘");
            System.out.println("1. 📝 Enter array");
            System.out.println("2. 🔄 Bubble Sort");
            System.out.println("3. 🎯 Selection Sort");
            System.out.println("4. 🔀 Merge Sort");
            System.out.println("5. 🚪 Exit");
            System.out.print("\n► Choose option (1-4): ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("📝 Enter numbers separated by spaces: ");
                    String input = scanner.nextLine();
                    String[] numbers = input.split(" ");
                    array = new int[numbers.length];
                    for (int i = 0; i < numbers.length; i++) {
                        array[i] = Integer.parseInt(numbers[i]);
                    }
                    printArray("✅ Array entered");
                    break;

                case 2:
                    if (array == null) {
                        System.out.println("❌ Please enter an array first!");
                    } else {
                        BubbleSort.sort(array,scanner);
                    }
                    break;

                case 3:
                    if (array == null) {
                        System.out.println("❌ Please enter an array first!");
                    } else {
                        SelectionSort.sort(array,scanner);
                    }
                    break;

                case 4:
                    if (array == null) {
                        System.out.println("❌ Please enter an array first!");
                    } else {
                        MergeSort.sort(array);
                    }
                    break;

                case 5:
                    System.out.println("\n👋 Thank you for using the Sorting Visualizer!");
                    System.out.println("Goodbye! 🌟");
                    return;

                default:
                    System.out.println("❌ Invalid option! Please choose 1-4.");
            }
        }
    }
}