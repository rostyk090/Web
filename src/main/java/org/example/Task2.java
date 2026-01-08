package org.example;

public class Task2 {
    public static void main(String[] args) {
        int[] values = {23, 12, 13, 17, 23, 19};

        for (int pass = 0; pass < values.length - 1; pass++) {
            boolean swapped = false;
            for (int i = 0; i < values.length - 1 - pass; i++) {
                if (values[i] > values[i + 1]) {
                    int t = values[i];
                    values[i] = values[i + 1];
                    values[i + 1] = t;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }

        for (int i = 0; i < values.length; i++) {
            System.out.print(values[i]);
            if (i < values.length - 1) System.out.print(" ");
        }
        System.out.println();
    }
}
