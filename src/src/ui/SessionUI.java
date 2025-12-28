package ui;

import domain.Session;
import filters.FilterClientsByEmail;
import filters.FilterClientsByNameContains;
import filters.FilterSessionsByClientId;
import filters.FilterSessionsByDate;
import service.SessionService;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SessionUI {
    private SessionService service;
    private Scanner scanner;

    public SessionUI(SessionService service, Scanner scanner){
        this.service = service;
        this.scanner = scanner;
    }

    private static LocalDateTime stringToDT(String dateTimeString){
        return LocalDateTime.parse(dateTimeString); //returns as yyyy-mm-ddThh:mm
    }

    private Session readSession(){
        scanner.nextLine();
        System.out.print("ID: ");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.print("Client IDs separated by commas: ");
        String line = scanner.nextLine();
        List<Integer> clientId = new ArrayList<>();
        for (String singleId : line.split(",")) {
            clientId.add(Integer.parseInt(singleId.trim()));
        }
        System.out.print("Date and Time (yyyy-mm-ddThh:mm): ");
        LocalDateTime dateTime = stringToDT(scanner.nextLine());
        System.out.print("Workout: ");
        String workout = scanner.nextLine();
        return new Session(id, clientId, dateTime, workout);
    }

    private void listSessions() {
        for(Session session : service.getAll()){
            System.out.println(session);
        }
    }

    public void run(){
        while(true){
            System.out.println("\n SessionUI ");
            System.out.println(Constants.ADD_CHOICE + ". Add Session");
            System.out.println(Constants.UPDATE_CHOICE + ". Update Session");
            System.out.println(Constants.DELETE_CHOICE + ". Delete Session");
            System.out.println(Constants.LIST_CHOICE + ". List Sessions");
            System.out.println(Constants.FILTER_SESSION_ID_CHOICE + ". Filter by Client ID");
            System.out.println(Constants.FILTER_SESSION_DATERANGE_CHOICE + ". Filter by Date Range");
            System.out.println(Constants.EXIT_CHOICE + ". Exit");
            try {
                int choice = Integer.parseInt(scanner.next());
                switch (choice) {
                    case Constants.ADD_CHOICE: {service.add(readSession()); break;}
                    case Constants.UPDATE_CHOICE: {service.update(readSession()); break;}
                    case Constants.DELETE_CHOICE: {
                        System.out.println("ID: ");
                        int id = Integer.parseInt(scanner.next());
                        service.delete(id);
                        break;
                    }
                    case Constants.LIST_CHOICE: {
                        service.setFilter(null);
                        listSessions();
                        break;
                    }
                    case Constants.FILTER_CLIENT_SUBSTRING_CHOICE: {
                        System.out.println("Client ID ");
                        int id = Integer.parseInt(scanner.next());
                        service.setFilter(new FilterSessionsByClientId(id));
                        listSessions();
                        break;
                    }
                    case Constants.FILTER_SESSION_DATERANGE_CHOICE: {
                        System.out.println("From Date(yyyy-mm-ddThh:mm): ");
                        String from = scanner.next();
                        System.out.println("To Date(yyyy-mm-ddThh:mm): ");
                        String to = scanner.next();
                        service.setFilter(new FilterSessionsByDate(stringToDT(from), stringToDT(to)));
                        listSessions();
                        break;
                    }
                    case Constants.EXIT_CHOICE: {
                        scanner.nextLine();
                        return;
                    }
                    default:
                        System.out.println("Invalid option");
                }
            }
            catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
            catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Please use yyyy-MM-ddTHH:mm.");
            }
            catch (IllegalArgumentException exception) {
                System.out.println("An error has been detected: " + exception.getMessage());
            }
            catch (RuntimeException exception) {
                System.out.println("An error has been detected: " + exception.getMessage());
            }
        }
    }
}
