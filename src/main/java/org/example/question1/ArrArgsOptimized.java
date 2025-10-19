package org.example.question1;

public class ArrArgsOptimized {

    /**
     * Some optimizations:
     * 1. Remove infinite loop iteration
     * 2. Use simple loop for iteration. Other option was to use streams but that is more expensive for smaller data
     * 3. Add null checks
     * 4. No need to catch the ArrayIndexOutOfBoundsException since we are iterating until args.length
     * */
    public static void main(String[] args) {
        if (args == null || args.length == 0) {
            System.out.println("No command-line arguments provided.");
            return;
        }

        for (int i = 0; i < args.length; i++) {
            System.out.println("Argument[" + i + "] = " + args[i]);
        }
    }
}