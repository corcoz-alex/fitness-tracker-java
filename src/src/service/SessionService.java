package service;

import domain.Session;
import filters.IFilter;
import repository.FilteredRepository;

public class SessionService {
    private FilteredRepository<Session> repo;

    public SessionService(FilteredRepository<Session> repo) {
        this.repo = repo;
    }

    public void add(Session session) {
        repo.add(session);
    }
    public void update(Session session) {
        repo.modify(session);
    }
    public void delete(int id) {
        repo.delete(id);
    }
    public Session get(int id) {
        return repo.findById(id);
    }
    public Iterable<Session> getAll() {
        return repo.getAll();
    }
    public void setFilter(IFilter<Session> filter) {
        repo.setFilter(filter);
    }
}
