package filters;

import domain.Client;

public class FilterClientsByEmail implements IFilter<Client> {
    private String emailDomain;

    public FilterClientsByEmail(String emailDomain) {
        this.emailDomain = emailDomain.toLowerCase();
    }

    @Override
    public boolean accept(Client initialClient) {
        return initialClient.getEmail().toLowerCase().contains(emailDomain);
    }
}
