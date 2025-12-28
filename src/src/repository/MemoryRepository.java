package repository;

import domain.Identifiable;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class MemoryRepository<T extends Identifiable> implements IRepository<T> {
    protected Map<Integer, T> elements = new HashMap<>();

    @Override
    public void add(T objectToAdd) {
        int id = objectToAdd.getId();
        if(elements.containsKey(id)) {
            throw new RuntimeException("Element with id " + id + " already exists.");
        }
        elements.put(id, objectToAdd);
    }

    @Override
    public void delete(int id) {
        if(!elements.containsKey(id)) {
            throw new RuntimeException("Element with id " + id + " does not exist.");
        }
        elements.remove(id);
    }

    @Override
    public void modify(T objectToModify) {
        int id = objectToModify.getId();
        if(!elements.containsKey(id)) {
            throw new RuntimeException("Element with id " + id + " does not exist.");
        }
        elements.put(id, objectToModify);
    }

    @Override
    public T findById(int id) {
        T foundElement = elements.get(id);
        if(foundElement == null) {
            throw new RuntimeException("Element with id " + id + " does not exist.");
        }
        return foundElement;
    }

    @Override
    public Iterable<T> getAll() {
        Collection<T> allElements = elements.values();
        return allElements;
    }
}
