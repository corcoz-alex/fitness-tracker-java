package gui;

import domain.Client;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextArea;
import javafx.scene.control.ToggleButton;
import service.ReportService;

import java.util.List;
import java.util.Map;

public class ReportsGUIController {
    private ReportService service;

    public ReportsGUIController(ReportService service) {
        this.service = service;
    }

    @FXML
    private ToggleButton mostActiveButton;

    @FXML
    private ToggleButton noSessionsButton;

    @FXML
    private TextArea reportTextArea;

    @FXML
    private ToggleButton sessionCountButton;

    @FXML
    private MenuItem switchToClientsButton;

    @FXML
    private MenuItem switchToSessionsButton;

    @FXML
    private ToggleButton totalCountsButton;

    @FXML
    private ToggleButton workoutFrequencyButton;

    @FXML
    public void initialize() {
        reportTextArea.setEditable(false);
        reportTextArea.setText("Select a report from the left panel.");
    }

    private void unselectAllExcept(ToggleButton selected) {
        if (selected != totalCountsButton) totalCountsButton.setSelected(false);
        if (selected != sessionCountButton) sessionCountButton.setSelected(false);
        if (selected != workoutFrequencyButton) workoutFrequencyButton.setSelected(false);
        if (selected != mostActiveButton) mostActiveButton.setSelected(false);
        if (selected != noSessionsButton) noSessionsButton.setSelected(false);
    }

    @FXML
    void totalCountsButtonHandler(ActionEvent event) {
        unselectAllExcept(totalCountsButton);
        StringBuilder strBuilder = new StringBuilder();
        strBuilder.append("=== Total Counts ===\n\n");
        strBuilder.append("Total Clients: ").append(service.getTotalClients()).append("\n");
        strBuilder.append("Total Sessions: ").append(service.getTotalSessions()).append("\n");
        reportTextArea.setText(strBuilder.toString());
    }

    @FXML
    void sessionCountButtonHandler(ActionEvent event) {
        unselectAllExcept(sessionCountButton);
        Map<String, Long> counts = service.getSessionCountPerClient();

        StringBuilder strBuilder = new StringBuilder();
        strBuilder.append("=== Session Count per Client ===\n\n");

        if (counts.isEmpty()) {
            strBuilder.append("No session data available.");
        } else {
            counts.forEach((name, count) ->
                strBuilder.append(name).append(": ").append(count).append(" sessions\n"));
        }
        reportTextArea.setText(strBuilder.toString());
    }

    @FXML
    void workoutFrequencyButtonHandler(ActionEvent event) {
        unselectAllExcept(workoutFrequencyButton);
        Map<String, Long> counts = service.getWorkoutFrequency();

        StringBuilder strBuilder = new StringBuilder();
        strBuilder.append("=== Workout Frequency ===\n\n");

        if (counts.isEmpty()) {
            strBuilder.append("No workout data available.");
        } else {
            counts.entrySet().stream()
                    .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                    .forEach(entry ->
                        strBuilder.append(entry.getKey()).append(": ").append(entry.getValue()).append(" sessions\n"));
        }
        reportTextArea.setText(strBuilder.toString());
    }

    @FXML
    void mostActiveButtonHandler(ActionEvent event) {
        unselectAllExcept(mostActiveButton);
        StringBuilder strBuilder = new StringBuilder();
        strBuilder.append("=== Most Active Client ===\n\n");
        strBuilder.append(service.getMostActiveClient());
        reportTextArea.setText(strBuilder.toString());
    }

    @FXML
    void noSessionsButtonHandler(ActionEvent event) {
        unselectAllExcept(noSessionsButton);
        List<Client> clients = service.getClientsWithNoSessions();

        StringBuilder strBuilder = new StringBuilder();
        strBuilder.append("=== Clients with No Sessions ( • ᴖ • ｡) ===\n\n");

        if (clients.isEmpty()) {
            strBuilder.append("All clients have at least one session.");
        } else {
            clients.forEach(client ->
                strBuilder.append(client.getName()).append(" (ID: ").append(client.getId()).append(")\n"));
        }
        reportTextArea.setText(strBuilder.toString());
    }

    @FXML
    void switchToClientsButtonHandler(ActionEvent event) {
        GUI.switchToClients();
    }

    @FXML
    void switchToSessionsButtonHandler(ActionEvent event) {
        GUI.switchToSessions();
    }

}
