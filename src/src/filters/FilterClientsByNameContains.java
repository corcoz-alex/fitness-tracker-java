package filters;

import domain.Client;

public class FilterClientsByNameContains implements IFilter<Client>{
    private String substring;
    public FilterClientsByNameContains(String substring){
        this.substring = substring.toLowerCase();
    }
    @Override
    public boolean accept(Client client) {
        return client.getName().toLowerCase().contains(substring);
    }
}
