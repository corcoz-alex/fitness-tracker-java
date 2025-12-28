package repository;

import domain.Identifiable;

public abstract class FileRepository<T extends Identifiable> extends FilteredRepository<T> {
    protected final String fileName;

    public FileRepository(String fileName) {
        this.fileName = fileName;
    }

    protected abstract void readFromFile();

    protected abstract void writeToFile();

    @Override
    public void add(T objectToAdd) {
        super.add(objectToAdd);
        writeToFile();
    }

    @Override
    public void delete(int id) {
        super.delete(id);
        writeToFile();
    }

    @Override
    public void modify(T objectToModify) {
        super.modify(objectToModify);
        writeToFile();
    }
}

