package repository;

import domain.Identifiable;
import filters.IFilter;

import java.util.ArrayList;
import java.util.List;

public class FilteredRepository<T extends Identifiable> extends MemoryRepository<T> {
    private IFilter<T> filter;

    public void setFilter(IFilter<T> filter) {
        this.filter = filter;
    }

    @Override
    public Iterable<T> getAll() {
        if (filter == null) {
            return super.getAll();
        }
        List<T> list = new ArrayList<>();
        for (T selectedObject : super.getAll()) {
            if (filter.accept(selectedObject)) {
                list.add(selectedObject);
            }
        }
        return list;
    }
}
