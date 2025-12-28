package domain;

import java.io.Serializable;

public class Client implements Identifiable, Serializable {
    private int id;
    private String name;
    private String email;
    private String phone;

    public static final int MIN_ID_ALLOWED = 0;

    public Client(int id, String name, String email, String phone) {
        if (id < MIN_ID_ALLOWED) {
            throw new IllegalArgumentException("ID must be positive");
        }
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        if (email == null || email.isEmpty()) {
            throw new IllegalArgumentException("Email cannot be null or empty");
        }
        if (phone == null || phone.isEmpty()) {
            throw new IllegalArgumentException("Phone cannot be null or empty");
        }
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    @Override
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Client " +
                "ID: " + id +
                ", Name: " + name + " " +
                ", Email: " + email + " " +
                ", Phone: " + phone;
    }

    @Override
    public boolean equals(Object otherObject) {
        if (this == otherObject) return true;
        if (otherObject == null || getClass() != otherObject.getClass()) return false;
        Client client = (Client) otherObject;
        return id == client.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}
