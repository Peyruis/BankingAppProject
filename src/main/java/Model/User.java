package Model;

import ENUMS.UserStatus;

import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class User {
    private Long id;

    private  String username;
    private  String passwordHash;
    private String fullName;
    private String email;
    private String dni;
    private String phone;
    private UserStatus status;
    private LocalDate dateBirthday;

    private LocalDateTime createdAt;

    public User(String username, String passwordHash, String fullName, String email, String dni, String phone, LocalDate dateBirthday) {
        this.username = username;
        this.passwordHash = passwordHash;
        this.fullName = fullName;
        this.email = email;
        this.dni = dni;
        this.phone = phone;
        this.status = null;
        this.dateBirthday = dateBirthday;
        this.createdAt = null;
    }

    public User(String username, String password) {
        this.username = username;
        this.passwordHash = password;
        this.id = null;
        this.createdAt = null;
    }


    public Long getId() {
        return id;
    }



    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getDni() {
        return dni;
    }

    public String getPhone() {
        return phone;
    }

    public void setStatus(UserStatus status) {
        this.status = status;
    }

    public UserStatus getStatus() {
        return status;
    }

    public LocalDate getDateBirthday() {
        return this.dateBirthday;
    }

    public void setId(Long id) {
        this.id = id;
    }
    public String getUsername() {
        return username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public void updateAccess() {

        this.createdAt = LocalDateTime.now();
    }

}
