package repository;

import domain.Identifiable;

public interface EntityParser<T extends Identifiable> {
    T parseLine(String line);
    String toLine(T entity);
}

