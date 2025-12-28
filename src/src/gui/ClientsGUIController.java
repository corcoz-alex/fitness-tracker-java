package gui;

import domain.Client;
import filters.FilterClientsByEmail;
import filters.FilterClientsByNameContains;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import service.ClientService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ClientsGUIController {
    private ClientService service;

    public ClientsGUIController(ClientService service){
        this.service = service;
    }

    @FXML
    private TableView<Client> clientsTableView;

    @FXML
    private TableColumn<Client, String> emailColumn;

    @FXML
    private TableColumn<Client, Integer> idColumn;

    @FXML
    private TableColumn<Client, String> nameColumn;

    @FXML
    private TableColumn<Client, String> phoneColumn;

    @FXML
    public void initialize(){
        this.setColumns();
        this.populateTable();
    }

    @FXML
    private Button addButton;

    @FXML
    private TextField emailTextField;

    @FXML
    private TextField idTextField;

    @FXML
    private TextField nameTextField;

    @FXML
    private TextField phoneTextField;

    @FXML
    private MenuItem filterClientsNameButton;

    @FXML
    private MenuItem filterEmailDomainButton;

    @FXML
    private MenuItem resetFiltersButton;

    @FXML
    private MenuItem switchToReportsButton;

    @FXML
    private MenuItem switchToSessionsButton;

    private void setColumns(){
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
        phoneColumn.setCellValueFactory(new PropertyValueFactory<>("phone"));
    }

    private void populateTable(){
        List<Client> clients = new ArrayList<>();
        service.getAll().forEach(clients::add);
        clientsTableView.getItems().setAll(clients);
    }

    @FXML
    void addButtonHandler(ActionEvent event) {
        try {
            int id = Integer.parseInt(this.idTextField.getText());
            String name = this.nameTextField.getText();
            String email = this.emailTextField.getText();
            String phone = this.phoneTextField.getText();

            Client client = new Client(id, name, email, phone);
            service.add(client);
            populateTable();
            clearFields();
        } catch (NumberFormatException e) {
            showAlert("Invalid Input", "Please enter a valid number for ID.");
        } catch (IllegalArgumentException e) {
            showAlert("Validation Error", e.getMessage());
        } catch (RuntimeException e) {
            showAlert("Error", e.getMessage());
        }
    }

    private void clearFields() {
        idTextField.clear();
        nameTextField.clear();
        emailTextField.clear();
        phoneTextField.clear();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
    void removeButtonHandler(ActionEvent event) {
        try {
            Client selectedClient = clientsTableView.getSelectionModel().getSelectedItem();
            if (selectedClient == null) {
                showAlert("No Selection", "Please select somethin");
                return;
            }
            service.delete(selectedClient.getId());
            populateTable();
        } catch (RuntimeException e) {
            showAlert("Error", e.getMessage());
        }
    }

    @FXML
    void filterClientsNameHandler(ActionEvent event) {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Filter by Name");
        dialog.setHeaderText("Filter clients by name");
        dialog.setContentText("Enter name substring:");

        Optional<String> result = dialog.showAndWait();
        result.ifPresent(substring -> {
            if (!substring.trim().isEmpty()) {
                service.setFilter(new FilterClientsByNameContains(substring));
                populateTable();
            }
        });
    }

    @FXML
    void filterEmailDomainHandler(ActionEvent event) {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Filter by Email Domain");
        dialog.setHeaderText("Filter clients by email domain");
        dialog.setContentText("Enter email domain (gmail.com):");

        Optional<String> result = dialog.showAndWait();
        result.ifPresent(domain -> {
            if (!domain.trim().isEmpty()) {
                service.setFilter(new FilterClientsByEmail(domain));
                populateTable();
            }
        });
    }

    @FXML
    void resetFiltersHandler(ActionEvent event) {
        service.setFilter(null);
        populateTable();
    }

    @FXML
    void switchToReportsButtonHandler(ActionEvent event) {
        GUI.switchToReports();
    }

    @FXML
    void switchToSessionsButtonHandler(ActionEvent event) {
        GUI.switchToSessions();
    }
}
