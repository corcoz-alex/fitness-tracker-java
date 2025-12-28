package domain;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Session implements Identifiable, Serializable {
    private int id;
    private List<Integer> clientId;
    private LocalDateTime dateTime;
    private String workout;

    public static final int MIN_ID_ALLOWED = 0;

    public Session(int id, List<Integer> clientId, LocalDateTime dateTime, String workout) {
        if(id < 0 ) {
            throw new IllegalArgumentException("ID must be positive");
        }
        if(clientId.isEmpty()) {
            throw new IllegalArgumentException("Sessions must have at least one client");
        }
        if(dateTime == null ) {
            throw new IllegalArgumentException("DateTime cannot be empty");
        }
        if(workout == null || workout.isEmpty()) {
            throw new IllegalArgumentException("Workout cannot be empty");
        }
        this.id = id;
        this.clientId = new ArrayList<>(clientId);
        this.dateTime = dateTime;
        this.workout = workout;
    }

    @Override
    public int getId() {
        return id;
    }

    public String getWorkout() {
        return workout;
    }

    public void setWorkout(String workout) {
        this.workout = workout;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public List<Integer> getClientId() {
        return new ArrayList<>(clientId);
    }

    public void setClientId(List<Integer> clientId) {
        if(clientId == null || clientId.isEmpty()){
            throw new IllegalArgumentException("Sessions must have at least one client");
        }
        this.clientId = new ArrayList<>(clientId);
    }

    @Override
    public String toString() {
        return "Session ID: "
                + id + ", Client ID: "
                + clientId + ", DateTime: "
                + dateTime + ", Workout: "
                + workout;

    }

    @Override
    public boolean equals(Object otherObject) {
        if (otherObject == this) return true;
        if (otherObject != null && this.getClass() != otherObject.getClass()) return false;
        Session s = (Session)otherObject;
        return s.id == this.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(this.id);
    }
}
