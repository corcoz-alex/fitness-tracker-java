package main;

import domain.Client;
import domain.Session;
import repository.*;
import service.ClientService;
import service.ReportService;
import service.SessionService;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Initializer {

    public static FilteredRepository<Client> initClientRepository() {
        FilteredRepository<Client> repo = null;
        try {
            InputStream inputStream = new FileInputStream("settings.properties");
            Properties properties = new Properties();
            properties.load(inputStream);

            String repositoryType = properties.getProperty("Repository");
            String clientsFile = properties.getProperty("Clients");

            if ("binary".equalsIgnoreCase(repositoryType)) {
                repo = new BinaryFileRepository<>(clientsFile);
            } else if ("text".equalsIgnoreCase(repositoryType)) {
                repo = new TextFileRepository<>(clientsFile, new ClientParser());
            } else if ("database".equalsIgnoreCase(repositoryType)) {
                String location = properties.getProperty("Location");
                repo = new ClientDatabaseRepository(location, clientsFile);
            } else {
                throw new RuntimeException("Invalid repository type in settings.properties");
            }

            return repo;
        } catch (FileNotFoundException e) {
            throw new RuntimeException("settings.properties file not found: " + e.getMessage());
        } catch (IOException e) {
            throw new RuntimeException("Error loading settings.properties: " + e.getMessage());
        }
    }

    public static FilteredRepository<Session> initSessionRepository() {
        FilteredRepository<Session> repo = null;
        try {
            InputStream inputStream = new FileInputStream("settings.properties");
            Properties properties = new Properties();
            properties.load(inputStream);

            String repositoryType = properties.getProperty("Repository");
            String sessionsFile = properties.getProperty("Sessions");

            if ("binary".equalsIgnoreCase(repositoryType)) {
                repo = new BinaryFileRepository<>(sessionsFile);
            } else if ("text".equalsIgnoreCase(repositoryType)) {
                repo = new TextFileRepository<>(sessionsFile, new SessionParser());
            } else if ("database".equalsIgnoreCase(repositoryType)) {
                String location = properties.getProperty("Location");
                repo = new SessionDatabaseRepository(location, sessionsFile);
            } else {
                throw new RuntimeException("Invalid repository type in settings.properties");
            }

            return repo;
        } catch (FileNotFoundException e) {
            throw new RuntimeException("settings.properties file not found: " + e.getMessage());
        } catch (IOException e) {
            throw new RuntimeException("Error loading settings.properties: " + e.getMessage());
        }
    }

    public static ClientService initClientService() {
        FilteredRepository<Client> clientRepo = initClientRepository();
        return new ClientService(clientRepo);
    }


    public static SessionService initSessionService() {
        FilteredRepository<Session> sessionRepo = initSessionRepository();
        return new SessionService(sessionRepo);
    }


    public static ReportService initReportService(ClientService clientService, SessionService sessionService) {
        return new ReportService(clientService, sessionService);
    }
}

