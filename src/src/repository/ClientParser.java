package repository;

import domain.Client;

public class ClientParser implements EntityParser<Client> {
    @Override
    public Client parseLine(String line) {
        String[] parts = line.split(",");
        if (parts.length != 4) {
            throw new RuntimeException("Invalid line format: " + line);
        }
        int id = Integer.parseInt(parts[0].trim());
        String name = parts[1].trim();
        String email = parts[2].trim();
        String phone = parts[3].trim();
        return new Client(id, name, email, phone);
    }

    @Override
    public String toLine(Client client) {
        return client.getId() + "," + client.getName() + ","
                + client.getEmail() + "," + client.getPhone();
    }
}

