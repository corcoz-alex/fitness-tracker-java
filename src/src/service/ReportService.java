package service;

import domain.Client;
import domain.Session;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

public class ReportService {
    private final ClientService clientService;
    private final SessionService sessionService;

    public ReportService(ClientService clientService, SessionService sessionService) {
        this.clientService = clientService;
        this.sessionService = sessionService;
    }

    public int getTotalClients() {
        return (int) StreamSupport.stream(clientService.getAll().spliterator(), false).count();
    }

    public int getTotalSessions() {
        return (int) StreamSupport.stream(sessionService.getAll().spliterator(), false).count();
    }

    public Map<String, Long> getSessionCountPerClient() {
        List<Session> sessions = StreamSupport.stream(sessionService.getAll().spliterator(), false)
                .collect(Collectors.toList());

        Map<String, Long> countMap = new HashMap<>();
        for (Session session : sessions) {
            for (Integer clientId : session.getClientId()) {
                String clientName = getClientNameById(clientId);
                countMap.merge(clientName, 1L, Long::sum);
            }
        }
        return countMap;
    }

    private String getClientNameById(int clientId) {
        try {
            Client client = clientService.get(clientId);
            return client != null ? client.getName() : "Unknown (ID: " + clientId + ")";
        } catch (RuntimeException e) {
            return "Unknown (ID: " + clientId + ")";
        }
    }

    public Map<String, Long> getWorkoutFrequency() {
        return StreamSupport.stream(sessionService.getAll().spliterator(), false)
                .collect(Collectors.groupingBy(Session::getWorkout, Collectors.counting()));
    }

    public String getMostActiveClient() {
        Map<String, Long> sessionCount = getSessionCountPerClient();
        return sessionCount.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(entry -> entry.getKey() + " with " + entry.getValue() + " sessions")
                .orElse("No sessions found");
    }

    public List<Client> getClientsWithNoSessions() {
        Set<Integer> clientsWithSessions = new HashSet<>();
        StreamSupport.stream(sessionService.getAll().spliterator(), false)
                .forEach(session -> clientsWithSessions.addAll(session.getClientId()));

        return StreamSupport.stream(clientService.getAll().spliterator(), false)
                .filter(client -> !clientsWithSessions.contains(client.getId()))
                .collect(Collectors.toList());
    }
}

