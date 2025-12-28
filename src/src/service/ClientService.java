package service;

import domain.Client;
import filters.IFilter;
import repository.FilteredRepository;

public class ClientService {
    private FilteredRepository<Client> repo;

    public ClientService(FilteredRepository<Client> repo) {
        this.repo = repo;
    }

    public void add(Client client) {
        repo.add(client);
    }
    public void update(Client client) {
        repo.modify(client);
    }
    public void delete(int id){
        repo.delete(id);
    }
    public Client get(int id){
        return repo.findById(id);
    }
    public Iterable<Client> getAll(){
        return repo.getAll();
    }
    public void setFilter(IFilter<Client> filter){
        repo.setFilter(filter);
    }
}
