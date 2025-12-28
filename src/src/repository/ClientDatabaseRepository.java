package repository;

import domain.Client;
import ui.Constants;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClientDatabaseRepository extends FilteredRepository<Client> {
    private String url;
    private Connection connection = null;
    private String tableName;

    public ClientDatabaseRepository(String path, String tableName) {
        this.url = "jdbc:sqlite:" + path;
        this.tableName = tableName;
        loadData();
    }

    public void openConnection() {
        if (connection != null) {
            return;
        }
        try {
            connection = DriverManager.getConnection(url);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void closeConnection() {
        try {
            if (connection != null && connection.isClosed()) {
                return;
            }
            connection.close();
            connection = null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private void loadData() {
        openConnection();
        try (PreparedStatement prepStatement = connection.prepareStatement("SELECT * FROM " + tableName);
             ResultSet result = prepStatement.executeQuery()) {
            while (result.next()) {
                int id = result.getInt("id");
                String name = result.getString("name");
                String email = result.getString("email");
                String phone = result.getString("phone");
                elements.put(id, new Client(id, name, email, phone));
            }
            closeConnection();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void add(Client element) {
        int id = element.getId();
        if (elements.containsKey(id)) {
            throw new RuntimeException("Client with id " + id + " already exists.");
        }
        openConnection();
        try (PreparedStatement prepStatement = connection.prepareStatement("INSERT INTO " + tableName + " VALUES(?, ?, ?, ?)")) {
            prepStatement.setInt(Constants.ID_SQL, element.getId());
            prepStatement.setString(Constants.NAME_SQL, element.getName());
            prepStatement.setString(Constants.EMAIL_SQL, element.getEmail());
            prepStatement.setString(Constants.PHONE_SQL, element.getPhone());
            prepStatement.executeUpdate();
            closeConnection();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        elements.put(element.getId(), element);
    }

    @Override
    public void delete(int id) {
        openConnection();
        try (PreparedStatement prepStatement = connection.prepareStatement("DELETE FROM " + tableName + " WHERE id = ?")) {
            prepStatement.setInt(Constants.ID_SQL, id);
            prepStatement.executeUpdate();
            closeConnection();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        elements.remove(id);
    }

    @Override
    public void modify(Client element) {
        openConnection();
        try (PreparedStatement prepStatement = connection.prepareStatement("UPDATE " + tableName + " SET name = ?, email = ?, phone = ? WHERE id = ?")) {
            prepStatement.setString(Constants.FIRST_UPDATE_OPTION, element.getName());
            prepStatement.setString(Constants.SECOND_UPDATE_OPTION, element.getEmail());
            prepStatement.setString(Constants.THIRD_UPDATE_OPTION, element.getPhone());
            prepStatement.setInt(Constants.WHERE_UPDATE_OPTION, element.getId());
            prepStatement.executeUpdate();
            closeConnection();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        elements.put(element.getId(), element);
    }
}
