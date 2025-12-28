package gui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import main.Initializer;
import service.ClientService;
import service.ReportService;
import service.SessionService;

import java.io.IOException;

public class GUI extends Application {
    private static Stage primaryStage;
    private static ClientService clientService;
    private static SessionService sessionService;
    private static ReportService reportService;

    @Override
    public void start(Stage stage) throws Exception {
        primaryStage = stage;
        clientService = Initializer.initClientService();
        sessionService = Initializer.initSessionService();
        reportService = Initializer.initReportService(clientService, sessionService);

        switchToClients();
        primaryStage.show();
    }

    public static void switchToClients() {
        try {
            FXMLLoader loader = new FXMLLoader(GUI.class.getResource("ClientsGUI.fxml"));
            ClientsGUIController controller = new ClientsGUIController(clientService);
            loader.setController(controller);
            Scene scene = new Scene(loader.load());
            primaryStage.setTitle("Clients Management");
            primaryStage.setScene(scene);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void switchToSessions() {
        try {
            FXMLLoader loader = new FXMLLoader(GUI.class.getResource("SessionsGUI.fxml"));
            SessionsGUIController controller = new SessionsGUIController(sessionService);
            loader.setController(controller);
            Scene scene = new Scene(loader.load());
            primaryStage.setTitle("Sessions Management");
            primaryStage.setScene(scene);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void switchToReports() {
        try {
            FXMLLoader loader = new FXMLLoader(GUI.class.getResource("ReportsGUI.fxml"));
            ReportsGUIController controller = new ReportsGUIController(reportService);
            loader.setController(controller);
            Scene scene = new Scene(loader.load());
            primaryStage.setTitle("Reports");
            primaryStage.setScene(scene);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
