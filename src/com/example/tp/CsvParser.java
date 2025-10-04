package com.example.tp;

import java.io.*;
import java.nio.file.*;
import java.util.*;


public class CsvParser {

    // Lecture CSV
    public static List<Record> readCsv(String path) throws IOException {
        List<Record> records = new ArrayList<>();

        try (BufferedReader br = Files.newBufferedReader(Paths.get(path))) {
            String line;
            boolean isHeader = true;

            while ((line = br.readLine()) != null) {
                if (isHeader) { 
                    isHeader = false; // ignorer la ligne d'en-tête
                    continue; 
                }

                String[] parts = line.split(",");
                if (parts.length != 3) continue; // ligne invalide

                try {
                    int id = Integer.parseInt(parts[0].trim());
                    String name = parts[1].trim();
                    double score = Double.parseDouble(parts[2].trim());

                    records.add(new Record(id, name, score));
                } catch (NumberFormatException e) {
                    System.err.println("⚠ Ligne ignorée : " + line);
                }
            }
        }

        return records;
    }

    // Écriture CSV
    public static void writeCsv(List<Record> records, String path) throws IOException {
        try (BufferedWriter bw = Files.newBufferedWriter(Paths.get(path))) {
            // Écrire l'en-tête
            bw.write("id,name,score");
            bw.newLine();

            for (Record r : records) {
                bw.write(r.toString());
                bw.newLine();
            }
        }
    }
}
