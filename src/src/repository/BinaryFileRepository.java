package repository;

import domain.Identifiable;

import java.io.*;
import java.util.Map;

public class BinaryFileRepository<T extends Identifiable> extends FileRepository<T> {

    public BinaryFileRepository(String fileName) {
        super(fileName);
        readFromFile();
    }

    @Override
    protected void readFromFile() {
        File file = new File(fileName);
        if (!file.exists()) {
            return;
        }

        try (ObjectInputStream objInputStream = new ObjectInputStream(new FileInputStream(fileName))) {
            elements = (Map<Integer, T>) objInputStream.readObject();
        } catch (EOFException e) {
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException("Error reading from file: " + e.getMessage());
        }
    }

    @Override
    protected void writeToFile() {
        try (ObjectOutputStream objOutputStream = new ObjectOutputStream(new FileOutputStream(fileName))) {
            objOutputStream.writeObject(elements);
        } catch (IOException e) {
            throw new RuntimeException("Error writing to file: " + e.getMessage());
        }
    }
}

