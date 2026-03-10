package Repository;

import DB_CONFIG.DataBaseConfig;
import ENUMS.UserStatus;
import Interfaces.UserRepository;
import Model.User;

import java.sql.Date;

import java.sql.*;

import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

import static java.time.LocalDateTime.*;

public class UserRepositoryImpl implements UserRepository {

    private static final Logger LOGGER = Logger.getLogger(UserRepository.class.getName());


    public UserRepositoryImpl() {

    }

    // SQL SENTENCES
    private static final String UPDATE_DATETIME = """
                UPDATE users u
                SET u.last_access = CURRENT_TIMESTAMP
                WHERE u.id = ?       
            """;
    private static final String SELECT_USERNAME = "SELECT * FROM users u WHERE u.username = ?";
    private static final String EXIST_BY_USERNAME = """
            SELECT COUNT(*) 
            FROM users u 
            WHERE u.username = ?; 
                    
            """;
    public static final String INSERT_USER = """
            INSERT INTO users (username,password_hash ,full_name,email,dni,phone,date_birthday)
            VALUES (?,?,?,?,?,?,?)
            """;
    private static final String SELECT_BY_ID = """
                    SELECT * 
                    FROM users u
                    WHERE u.id = ?
            """;


    private User mapUser(ResultSet rs) throws SQLException {
        var id = rs.getLong("id");
        var username = rs.getString("username");
        var passwordHash = rs.getString("password_hash");
        var fullName = rs.getString("full_name");
        var email = rs.getString("email");
        var dni = rs.getString("dni");
        var phone = rs.getString("phone");
        var dateBirthday = rs.getDate("date_birthday");


        var user = new User(username, passwordHash,fullName,email,dni,phone, dateBirthday.toLocalDate());
        user.setId(id);

        user.setStatus(UserStatus.valueOf(rs.getString("status")));
        user.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());

        return user;
    }


    @Override
    public Optional<User> findByUsername(String username) {

        try (var conn = DataBaseConfig.getConnectionDb();
             var stmt = conn.prepareStatement(SELECT_USERNAME)) {

            stmt.setString(1, username);

            try (var rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapUser(rs));
                }
            }


        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "Error al buscar a " + username, ex);
        }

        return Optional.empty();
    }




    @Override
    public void save(User user) {
        try (var con = DataBaseConfig.getConnectionDb();
             var stmt = con.prepareStatement(INSERT_USER, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, user.getUsername());
            stmt.setString(2, user.getPasswordHash());
            stmt.setString(3,user.getFullName());
            stmt.setString(4,user.getEmail());
            stmt.setString(5,user.getDni());
            stmt.setString(6,user.getPhone());
            stmt.setDate(7,Date.valueOf(user.getDateBirthday()));

            var affect = stmt.executeUpdate();

            if (affect > 0) {

                try (var gk = stmt.getGeneratedKeys()) {
                    if (gk.next()) {
                        var generateId = gk.getLong(1);
                        user.setId(generateId);
                    }

                }
            }

        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "Error no se encontro la cuenta : " + user.getId(), ex);
        }

    }


    @Override
    public Optional<User> findById(Long id) {

        try (Connection con = DataBaseConfig.getConnectionDb();
             var stmt = con.prepareStatement(SELECT_BY_ID)) {
            stmt.setLong(1, id);
            try (var rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapUser(rs));
                }
            }

        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "Error no se encuentra  : " + id, ex);
        }

        return Optional.empty();

    }

    @Override
    public boolean exists(String username) {

        try (var conn = DataBaseConfig.getConnectionDb();
             var stmt = conn.prepareStatement(EXIST_BY_USERNAME)) {
            stmt.setString(1, username);
            try (var rs = stmt.executeQuery()) {
                if (rs.next())
                    return rs.getInt(1) > 0;
            }

        } catch (SQLException ex) {
            LOGGER.log(Level.SEVERE, "Error al buscar a " + username, ex);
        }

        return false;

    }


}


