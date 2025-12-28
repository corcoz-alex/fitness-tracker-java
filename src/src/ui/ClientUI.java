package ui;

import domain.Client;
import filters.FilterClientsByEmail;
import filters.FilterClientsByNameContains;
import service.ClientService;

import java.util.Scanner;


public class ClientUI {
    private ClientService service;
    private Scanner scanner;

    public ClientUI(ClientService service, Scanner scanner){
        this.service = service;
        this.scanner = scanner;
    }

    private Client readClient(){
        scanner.nextLine();
        System.out.print("ID: ");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Phone: ");
        String phone = scanner.nextLine();
        return new Client(id, name, email, phone);
    }

    private void listClients(){
        for(Client client : service.getAll()){
            System.out.println(client);
        }
    }

    public void run() {
        while(true) {
            System.out.println("\n ClientUI ");
            System.out.println(Constants.ADD_CHOICE + ". Add Client");
            System.out.println(Constants.UPDATE_CHOICE + ". Update Client");
            System.out.println(Constants.DELETE_CHOICE + ". Delete Client");
            System.out.println(Constants.LIST_CHOICE + ". List Clients");
            System.out.println(Constants.FILTER_CLIENT_SUBSTRING_CHOICE + ". Filter by Substring in Name");
            System.out.println(Constants.FILTER_CLIENT_DOMAIN_CHOICE + ". Filter by Domain");
            System.out.println(Constants.EXIT_CHOICE + ". Exit");
            try {
                int choice = Integer.parseInt(scanner.next());
                switch (choice) {
                    case Constants.ADD_CHOICE: {service.add(readClient()); break;}
                    case Constants.UPDATE_CHOICE: {service.update(readClient()); break;}
                    case Constants.DELETE_CHOICE: {
                        System.out.print("ID: ");
                        int id = Integer.parseInt(scanner.next());
                        service.delete(id);
                        break;
                    }
                    case Constants.LIST_CHOICE: {
                        service.setFilter(null);
                        listClients();
                        break;
                    }
                    case Constants.FILTER_CLIENT_SUBSTRING_CHOICE: {
                        System.out.print("Substring: ");
                        String substring = scanner.next();
                        service.setFilter(new FilterClientsByNameContains(substring));
                        listClients();
                        break;
                    }
                    case Constants.FILTER_CLIENT_DOMAIN_CHOICE: {
                        System.out.print("Email Domain: ");
                        String domain = scanner.next();
                        service.setFilter(new FilterClientsByEmail(domain));
                        listClients();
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
            catch (IllegalArgumentException exception) {
                System.out.println("An error has been detected: " + exception.getMessage());
            }
            catch (RuntimeException exception) {
                System.out.println("An error has been detected: " + exception.getMessage());
            }
        }
    }
}
