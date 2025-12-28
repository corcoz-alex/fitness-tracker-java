package repository;

import domain.Identifiable;

import java.io.*;

public class TextFileRepository<T extends Identifiable> extends FileRepository<T> {
    private final EntityParser<T> parser;

    public TextFileRepository(String fileName, EntityParser<T> parser) {
        super(fileName);
        this.parser = parser;
        readFromFile();
    }

    @Override
    protected void readFromFile() {
        File file = new File(fileName);
        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                T entity = parser.parseLine(line);
                elements.put(entity.getId(), entity);
            }
        } catch (IOException e) {
            throw new RuntimeException("Error reading from file: " + e.getMessage());
        }
    }

    @Override
    protected void writeToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (T entity : elements.values()) {
                writer.write(parser.toLine(entity));
                writer.newLine();
            }
        } catch (IOException e) {
            throw new RuntimeException("Error writing to file: " + e.getMessage());
        }
    }
}

