package com.loanmanagement.service;

import com.loanmanagement.dao.ClientDAO;
import com.loanmanagement.model.Client;
import jakarta.persistence.PersistenceException;
import java.sql.SQLException;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

public class ClientService {

    private static final Pattern EMAIL = Pattern.compile("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$");
    private static final String UNIQUE_VIOLATION_SQLSTATE = "23000"; // MySQL integrity constraint violation SQLState
    private static final int MYSQL_DUPLICATE_ENTRY_CODE = 1062;

    private final ClientDAO clientDAO;

    public ClientService(ClientDAO clientDAO) {
        this.clientDAO = clientDAO;
    }

    public Client registerClient(Client client) {
        if (client == null) {
            throw new IllegalArgumentException("Client is required");
        }
        normalize(client);
        validate(client);

        if (clientDAO.findByEmail(client.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email already registered");
        }

        try {
            return clientDAO.save(client);
        } catch (PersistenceException ex) {
            if (isDuplicateKeyViolation(ex)) { // lost a race: the DB decides
                throw new IllegalArgumentException("Email already registered", ex);
            }
            throw ex;
        }
    }

    public List<Client> findAll() {
        return clientDAO.findAll();
    }

    private static void normalize(Client c) {
        c.setFirstName(clean(c.getFirstName()));
        c.setLastName(clean(c.getLastName()));
        c.setEmail(clean(c.getEmail()).toLowerCase(Locale.ROOT));
        String phone = clean(c.getPhone());
        c.setPhone(phone.isEmpty() ? null : phone);
    }

    private static void validate(Client c) {
        if (c.getFirstName().isEmpty()) {
            throw new IllegalArgumentException("First name is required");
        }
        if (c.getLastName().isEmpty()) {
            throw new IllegalArgumentException("Last name is required");
        }
        if (c.getEmail().isEmpty()) {
            throw new IllegalArgumentException("Email is required");
        }
        if (!EMAIL.matcher(c.getEmail()).matches()) {
            throw new IllegalArgumentException("Invalid email format");
        }
    }

    private static String clean(String value) {
        return value == null ? "" : value.trim();
    }

    private static boolean isDuplicateKeyViolation(Throwable t) {
        for (; t != null; t = t.getCause()) {
            if (t instanceof SQLException sql) {
                if (sql.getErrorCode() == MYSQL_DUPLICATE_ENTRY_CODE
                        || UNIQUE_VIOLATION_SQLSTATE.equals(sql.getSQLState())) {
                    return true;
                }
            }
        }
        return false;
    }
}
