package repository;

import domain.Identifiable;

public interface IRepository<T extends Identifiable> {
    void add(T element);
    void delete(int id);
    void modify(T elemement);
    T findById(int id);
    Iterable<T> getAll();
}
