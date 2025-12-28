package repository;

import domain.Session;
import ui.Constants;

import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SessionDatabaseRepository extends FilteredRepository<Session> {
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
    private String url;
    private Connection connection = null;
    private String tableName;

    public SessionDatabaseRepository(String path, String tableName) {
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
                String clientIdsString = result.getString("clientIds");
                List<Integer> clientIds = Arrays.stream(clientIdsString.split(";"))
                        .map(String::trim)
                        .map(Integer::parseInt)
                        .collect(Collectors.toList());
                LocalDateTime dateTime = LocalDateTime.parse(result.getString("dateTime"), DATE_FORMATTER);
                String workout = result.getString("workout");
                elements.put(id, new Session(id, clientIds, dateTime, workout));
            }
            closeConnection();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void add(Session element) {
        int id = element.getId();
        if (elements.containsKey(id)) {
            throw new RuntimeException("Session with id " + id + " already exists.");
        }
        openConnection();
        try (PreparedStatement prepStatement = connection.prepareStatement("INSERT INTO " + tableName + " VALUES(?, ?, ?, ?)")) {
            prepStatement.setInt(Constants.ID_SQL, element.getId());
            String clientIdsString = element.getClientId().stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining(";"));
            prepStatement.setString(Constants.CLIENT_ID_SQL, clientIdsString);
            prepStatement.setString(Constants.DATE_SQL, element.getDateTime().format(DATE_FORMATTER));
            prepStatement.setString(Constants.WORKOUT_SQL, element.getWorkout());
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
            prepStatement.setInt(1, id);
            prepStatement.executeUpdate();
            closeConnection();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        elements.remove(id);
    }

    @Override
    public void modify(Session element) {
        openConnection();
        try (PreparedStatement prepStatement = connection.prepareStatement("UPDATE " + tableName + " SET clientIds = ?, dateTime = ?, workout = ? WHERE id = ?")) {
            String clientIdsString = element.getClientId().stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining(";"));
            prepStatement.setString(Constants.FIRST_UPDATE_OPTION, clientIdsString);
            prepStatement.setString(Constants.SECOND_UPDATE_OPTION, element.getDateTime().format(DATE_FORMATTER));
            prepStatement.setString(Constants.THIRD_UPDATE_OPTION, element.getWorkout());
            prepStatement.setInt(Constants.WHERE_UPDATE_OPTION, element.getId());
            prepStatement.executeUpdate();
            closeConnection();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        elements.put(element.getId(), element);
    }
}
