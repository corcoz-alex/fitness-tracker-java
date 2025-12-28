package main;

import service.ClientService;
import service.ReportService;
import service.SessionService;
import ui.ClientUI;
import ui.ReportUI;
import ui.SessionUI;
import ui.AppUI;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ClientService clientService = Initializer.initClientService();
        SessionService sessionService = Initializer.initSessionService();
        ReportService reportService = Initializer.initReportService(clientService, sessionService);

        Scanner scanner = new Scanner(System.in);
        ClientUI clientUI = new ClientUI(clientService, scanner);
        SessionUI sessionUI = new SessionUI(sessionService, scanner);
        ReportUI reportUI = new ReportUI(reportService, scanner);

        new AppUI(clientUI, sessionUI, reportUI, scanner).run();
    }
}
