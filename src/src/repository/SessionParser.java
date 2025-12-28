package repository;

import domain.Session;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SessionParser implements EntityParser<Session> {
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    @Override
    public Session parseLine(String line) {
        String[] parts = line.split(",", 4);
        if (parts.length != 4) {
            throw new RuntimeException("Invalid line format: " + line);
        }
        int id = Integer.parseInt(parts[0].trim());

        // Parse client IDs - format: [1;2;3]
        String clientIdsStr = parts[1].trim();
        clientIdsStr = clientIdsStr.substring(1, clientIdsStr.length() - 1); // Remove [ and ]
        List<Integer> clientIds = Arrays.stream(clientIdsStr.split(";"))
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(Collectors.toList());

        LocalDateTime dateTime = LocalDateTime.parse(parts[2].trim(), DATE_FORMATTER);
        String workout = parts[3].trim();

        return new Session(id, clientIds, dateTime, workout);
    }

    @Override
    public String toLine(Session session) {
        String clientIdsStr = session.getClientId().stream()
                .map(String::valueOf)
                .collect(Collectors.joining(";"));
        return session.getId() + ",[" + clientIdsStr + "],"
                + session.getDateTime().format(DATE_FORMATTER) + ","
                + session.getWorkout();
    }
}

