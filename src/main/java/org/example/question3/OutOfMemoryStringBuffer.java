package org.example.question3;

public class OutOfMemoryStringBuffer {
    public static void main(String[] args) {
        try {
            StringBuffer sb = new StringBuffer();
            for (int i = 0; i < 100_000_000_0; i++) { // 1000 million appends
                sb.append("HelloWorld"); // ~10 chars * 2 bytes = 20 bytes each
            }
            System.out.println("Completed successfully!");
        } catch (OutOfMemoryError e) {
            System.err.println("OutOfMemoryError occurred: " + e.getMessage());
        }
    }
}
