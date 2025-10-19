package org.example.question3;

public class OutOfMemoryStringBufferFixWithGcc {
    public static void main(String[] args) {
        try {
            StringBuffer sb = new StringBuffer();
            for (int i = 0; i < 100_000_000_0; i++) { // 1000 million appends

                if (i % 1000000 == 0) {
                    sb = new StringBuffer(); // discard old buffer
                    System.gc();             // (optional) suggest GC
                }

                sb.append("HelloWorld");
            }

            System.out.println("Completed successfully!");
        } catch (OutOfMemoryError e) {
            System.err.println("OutOfMemoryError occurred: " + e.getMessage());
        }
    }
}
