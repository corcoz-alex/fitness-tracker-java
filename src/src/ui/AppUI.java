package ui;

import java.util.Scanner;

public class AppUI {
    private final ClientUI clientUI;
    private final SessionUI sessionUI;
    private final ReportUI reportUI;
    private final Scanner scanner;

    public AppUI(ClientUI clientsUI, SessionUI sessionsUI, ReportUI reportUI, Scanner scanner) {
        this.clientUI = clientsUI;
        this.sessionUI = sessionsUI;
        this.reportUI = reportUI;
        this.scanner = scanner;
    }

    public void run() {
        while (true) {
            System.out.println("\n Gym Manager ");
            System.out.println(Constants.CLIENT_MENU_CHOICE + ". Client Menu");
            System.out.println(Constants.SESSION_MENU_CHOICE + ". Session Menu");
            System.out.println(Constants.REPORTS_MENU_CHOICE + ". Reports Menu");
            System.out.println(Constants.EXIT_CHOICE + ". Exit");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case Constants.CLIENT_MENU_CHOICE: {clientUI.run(); break;}
                    case Constants.SESSION_MENU_CHOICE: {sessionUI.run(); break;}
                    case Constants.REPORTS_MENU_CHOICE: {reportUI.run(); break;}
                    case Constants.EXIT_CHOICE: return;
                    default: System.out.println("Unknown.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }
}
