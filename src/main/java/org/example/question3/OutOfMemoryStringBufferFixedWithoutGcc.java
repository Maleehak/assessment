package org.example.question3;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class OutOfMemoryStringBufferFixedWithoutGcc {
    public static void main(String[] args) {
        int totalRecords = 100_000_000_0;   // 1000 million records
        int batchSize = 100_000;          // process 100k at a time
        StringBuffer sb = new StringBuffer();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("output.txt"))) {
            for (int i = 1; i <= totalRecords; i++) {
                sb.append("HelloWorld").append(i).append("\n");

                // When batch limit is reached, write to file and clear buffer
                if (i % batchSize == 0) {
                    writer.write(sb.toString()); // stream to disk
                    sb.setLength(0);             // clear buffer
                    System.out.println("Written batch: " + i);
                }
            }

            // Write remaining records if any
            if (sb.length() > 0) {
                writer.write(sb.toString());
                sb.setLength(0);
            }

            System.out.println("All records written successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

