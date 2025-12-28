package filters;

import domain.Session;

import java.time.LocalDateTime;

public class FilterSessionsByDate implements IFilter<Session>{
    private LocalDateTime dateFrom, dateTo;

    public FilterSessionsByDate(LocalDateTime dateFrom, LocalDateTime dateTo){
        this.dateFrom = dateFrom;
        this.dateTo = dateTo;
    }

    @Override
    public boolean accept(Session initialSession) {
        boolean checkBefore = (dateFrom == null) || (!initialSession.getDateTime().isBefore(dateFrom));
        boolean checkAfter = (dateTo == null) || (!initialSession.getDateTime().isAfter(dateTo));
        return checkBefore && checkAfter;
    }
}
