package ui;

import domain.Client;
import domain.Session;
import service.ReportService;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class ReportUI {
    private final ReportService reportService;
    private final Scanner scanner;

    public ReportUI(ReportService reportService, Scanner scanner) {
        this.reportService = reportService;
        this.scanner = scanner;
    }

    public void run() {
        while (true) {
            System.out.println("\n Reports Menu");
            System.out.println(Constants.REPORT_TOTAL_COUNTS + ". Total Counts");
            System.out.println(Constants.REPORT_SESSION_COUNT_PER_CLIENT + ". Session Count per Client");
            System.out.println(Constants.REPORT_WORKOUT_FREQUENCY + ". Workout Frequency");
            System.out.println(Constants.REPORT_MOST_ACTIVE_CLIENT + ". Most Active Client");
            System.out.println(Constants.REPORT_CLIENTS_NO_SESSIONS + ". Clients with No Sessions");
            System.out.println(Constants.EXIT_CHOICE + ". Back");
            System.out.print("Choice: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case Constants.REPORT_TOTAL_COUNTS: totalCounts(); break;
                    case Constants.REPORT_SESSION_COUNT_PER_CLIENT: sessionCountPerClient(); break;
                    case Constants.REPORT_WORKOUT_FREQUENCY: workoutFrequency(); break;
                    case Constants.REPORT_MOST_ACTIVE_CLIENT: mostActiveClient(); break;
                    case Constants.REPORT_CLIENTS_NO_SESSIONS: clientsWithNoSessions(); break;
                    case Constants.EXIT_CHOICE: return;
                    default: System.out.println("Invalid choice.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    private void totalCounts() {
        System.out.println("\n Total Counts");
        System.out.println("Total Clients: " + reportService.getTotalClients());
        System.out.println("Total Sessions: " + reportService.getTotalSessions());
    }

    private void sessionCountPerClient() {
        Map<String, Long> counts = reportService.getSessionCountPerClient();

        if (counts.isEmpty()) {
            System.out.println("No session data available.");
            return;
        }

        System.out.println("\n Session Count per Client");
        counts.forEach((name, count) -> System.out.println(name + ": " + count + " sessions"));
    }

    private void workoutFrequency() {
        Map<String, Long> counts = reportService.getWorkoutFrequency();

        if (counts.isEmpty()) {
            System.out.println("No workout data available.");
            return;
        }

        System.out.println("\n Workout Frequency");
        counts.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .forEach(entry -> System.out.println(entry.getKey() + ": " + entry.getValue() + " sessions"));
    }

    private void mostActiveClient() {
        System.out.println("\n Most Active Client");
        System.out.println(reportService.getMostActiveClient());
    }

    private void clientsWithNoSessions() {
        List<Client> clients = reportService.getClientsWithNoSessions();

        if (clients.isEmpty()) {
            System.out.println("All clients have at least one session.");
            return;
        }

        System.out.println("\n Clients with No Sessions");
        clients.forEach(client -> System.out.println(client.getName() + " (ID: " + client.getId() + ")"));
    }
}

