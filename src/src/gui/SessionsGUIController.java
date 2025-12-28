package gui;

import domain.Session;
import filters.FilterSessionsByClientId;
import filters.FilterSessionsByDate;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import service.SessionService;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class SessionsGUIController {
    private SessionService service;

    public SessionsGUIController(SessionService service) {
        this.service = service;
    }

    @FXML
    private TableView<Session> sessionsTableView;

    @FXML
    private TableColumn<Session, Integer> idSessionColumn;

    @FXML
    private TableColumn<Session, String> clientsIdColumn;

    @FXML
    private TableColumn<Session, String> dateAndTimeColumn;

    @FXML
    private TableColumn<Session, String> workoutColumn;

    @FXML
    private TextField idSessionTextField;

    @FXML
    private TextField clientsIdTextField;

    @FXML
    private TextField dateTimeTextField;

    @FXML
    private TextField workoutTextField;

    @FXML
    private Button sessionAddButton;

    @FXML
    private Button sessionRemoveButton;

    @FXML
    private MenuItem filterSessionsClientId;

    @FXML
    private MenuItem filterByDate;

    @FXML
    private MenuItem resetFiltersButton;

    @FXML
    private MenuItem switchToClientsButton;

    @FXML
    private MenuItem switchToReportsButton;

    @FXML
    public void initialize() {
        this.setColumns();
        this.populateTable();
    }

    private void populateTable() {
        List<Session> sessions = new ArrayList<>();
        service.getAll().forEach(sessions::add);
        sessionsTableView.getItems().setAll(sessions);
    }

    private void setColumns() {
        idSessionColumn.setCellValueFactory(new PropertyValueFactory<>("id"));

        clientsIdColumn.setCellValueFactory(cellData -> {
            List<Integer> clientIds = cellData.getValue().getClientId();
            String clientIdsString = clientIds.stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining(", "));
            return new SimpleStringProperty(clientIdsString);
        });

        dateAndTimeColumn.setCellValueFactory(cellData -> {
            LocalDateTime dateTime = cellData.getValue().getDateTime();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            return new SimpleStringProperty(dateTime.format(formatter));
        });

        workoutColumn.setCellValueFactory(new PropertyValueFactory<>("workout"));
    }

    @FXML
    void sessionAddButtonHandler(ActionEvent event) {
        try {
            int id = Integer.parseInt(this.idSessionTextField.getText());

            String clientIdsInput = this.clientsIdTextField.getText();
            List<Integer> clientIds = new ArrayList<>();
            for (String singleId : clientIdsInput.split(",")) {
                clientIds.add(Integer.parseInt(singleId.trim()));
            }

            LocalDateTime dateTime = LocalDateTime.parse(this.dateTimeTextField.getText());

            String workout = this.workoutTextField.getText();

            Session session = new Session(id, clientIds, dateTime, workout);
            service.add(session);
            populateTable();
            clearFields();
        } catch (NumberFormatException e) {
            showAlert("Invalid Input", "Please enter valid numbers for ID and Client IDs.");
        } catch (DateTimeParseException e) {
            showAlert("Invalid Date Format", "Date format must be yyyy-MM-ddTHH:mm");
        } catch (IllegalArgumentException e) {
            showAlert("Validation Error", e.getMessage());
        } catch (RuntimeException e) {
            showAlert("Error", e.getMessage());
        }
    }

    private void clearFields() {
        idSessionTextField.clear();
        clientsIdTextField.clear();
        dateTimeTextField.clear();
        workoutTextField.clear();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
    void sessionRemoveButtonHandler(ActionEvent event) {
        try {
            Session selectedSession = sessionsTableView.getSelectionModel().getSelectedItem();
            if (selectedSession == null) {
                showAlert("No Selection", "Please select a session to remove.");
                return;
            }
            service.delete(selectedSession.getId());
            populateTable();
        } catch (RuntimeException e) {
            showAlert("Error", e.getMessage());
        }
    }

    @FXML
    void filterSessionsClientIdHandler(ActionEvent event) {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Filter by Client ID");
        dialog.setHeaderText("Filter sessions by client ID");
        dialog.setContentText("Enter client ID:");

        Optional<String> result = dialog.showAndWait();
        result.ifPresent(clientIdStr -> {
            try {
                if (!clientIdStr.trim().isEmpty()) {
                    int clientId = Integer.parseInt(clientIdStr.trim());
                    service.setFilter(new FilterSessionsByClientId(clientId));
                    populateTable();
                }
            } catch (NumberFormatException e) {
                showAlert("Invalid Input", "Please enter a valid number for Client ID.");
            }
        });
    }

    @FXML
    void filterByDateHandler(ActionEvent event) {
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Filter by Date Range");
        dialog.setHeaderText("Enter date range (yyyy-MM-ddTHH:mm)");

        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        TextField fromDateField = new TextField();
        fromDateField.setPromptText("From: yyyy-MM-ddTHH:mm");
        TextField toDateField = new TextField();
        toDateField.setPromptText("To: yyyy-MM-ddTHH:mm");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.add(new Label("From Date:"), 0, 0);
        grid.add(fromDateField, 1, 0);
        grid.add(new Label("To Date:"), 0, 1);
        grid.add(toDateField, 1, 1);

        dialog.getDialogPane().setContent(grid);

        Optional<ButtonType> result = dialog.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.OK) {
            try {
                String fromStr = fromDateField.getText().trim();
                String toStr = toDateField.getText().trim();

                LocalDateTime fromDate = fromStr.isEmpty() ? null : LocalDateTime.parse(fromStr);
                LocalDateTime toDate = toStr.isEmpty() ? null : LocalDateTime.parse(toStr);

                if (fromDate != null || toDate != null) {
                    service.setFilter(new FilterSessionsByDate(fromDate, toDate));
                    populateTable();
                }
            } catch (DateTimeParseException e) {
                showAlert("Invalid Date Format", "Please enter dates like dis: yyyy-MM-ddTHH:mm");
            }
        }
    }

    @FXML
    void resetFiltersHandler(ActionEvent event) {
        service.setFilter(null);
        populateTable();
    }

    @FXML
    void switchToClientsButtonHandler(ActionEvent event) {
        GUI.switchToClients();
    }

    @FXML
    void switchToReportsButtonHandler(ActionEvent event) {
        GUI.switchToReports();
    }
}
