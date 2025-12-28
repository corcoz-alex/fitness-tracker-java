package filters;

import domain.Session;

public class FilterSessionsByClientId implements IFilter<Session> {
    private int clientId;

    public FilterSessionsByClientId(int clientId){
        this.clientId = clientId;
    }

    @Override
    public boolean accept(Session initialSession) {
        return initialSession.getClientId().contains(clientId);
    }
}
