package Controllers;

import BankingApp.App;
import BankingApp.AppContext;
import Model.User;
import PATHZ.PATH;
import Scene.SceneManager;
import Service.AuthService;
import Service.RegisterService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.time.LocalDate;
import java.time.Period;
import java.util.Optional;

import static BankingApp.App.showMessage;

public class RegisterController {


    private final RegisterService registerService = AppContext.getRegisterService();


    @FXML
    private PasswordField txtPassword;

    @FXML
    private PasswordField txtPasswordConfirm;

    @FXML
    private TextField txtUsername;

    @FXML
    private DatePicker dateBirthdayUser;

    @FXML
    private TextField txtDni;

    @FXML
    private TextField txtEmail;

    @FXML
    private TextField txtFullName;
    @FXML
    private TextField txtPhoneNumber;

    @FXML
    void btnRegister(ActionEvent event) {
        RegisterUser();
    }

    @FXML
    void btnVolverLogin(ActionEvent event) {
        SceneManager.switchScenes(PATH.FXML_LOGIN, "LOGIN");
    }


    private void RegisterUser() {
        String username = txtUsername.getText().trim();
        String password = txtPassword.getText().trim();

        var validateFields = validateRegisterFields(username, password);

        if (validateFields.isEmpty())
            return;

        var user = validateFields.get();

        var resultRegister = registerService.register(user);

        if (resultRegister.isEmpty()) {
            showMessage("Error", "No se pudo registrar", Alert.AlertType.ERROR);
            return;
        }
        App.showMessage("Success", "Usuario " + resultRegister.get().getUsername() + " creado", Alert.AlertType.INFORMATION);
    }


    private Optional<User> validateRegisterFields(String username, String password) {


        var fullName = txtFullName.getText().trim();
        var email = txtEmail.getText().trim();
        var dni = txtDni.getText().trim();
        var phone = txtPhoneNumber.getText().trim();
        var dateBirthday = dateBirthdayUser.getValue();


        String passwordConfirm = txtPasswordConfirm.getText().trim();
        if (username.isBlank()) {
            App.showMessage("Error", "Username vacío", Alert.AlertType.ERROR);
            return Optional.empty();
        }

        if (fullName.isEmpty()) {
            showMessage("Error", "Full name is empty", Alert.AlertType.ERROR);
            return Optional.empty();
        }
        if (email.isEmpty()) {
            showMessage("Error", "email is empty", Alert.AlertType.ERROR);
            return Optional.empty();
        }
        if (phone.isEmpty()) {
            showMessage("Error", "phone name is empty", Alert.AlertType.ERROR);
            return Optional.empty();
        }
        if (dni.isEmpty()) {
            showMessage("Error", "dni is empty", Alert.AlertType.ERROR);
            return Optional.empty();
        }

        if (username.length() < 3) {
            App.showMessage("Error", "Username muy corto", Alert.AlertType.ERROR);
            return Optional.empty();
        }

        if (password.isBlank()) {
            App.showMessage("Error", "Password vacío", Alert.AlertType.ERROR);
            return Optional.empty();
        }

        if (password.length() < 4) {
            showMessage("Error", "Password muy corto", Alert.AlertType.ERROR);
            return Optional.empty();
        }

        if (!password.equals(passwordConfirm)) {
            showMessage("Error", "Password es diferente a la confirmacion de password", Alert.AlertType.ERROR);
            return Optional.empty();
        }


        if (dateBirthday == null) {
            showMessage("Error", "La fecha de nacimiento es obligatoria", Alert.AlertType.ERROR);
            return Optional.empty();
        }

        if (dateBirthday.isAfter(LocalDate.now())) {
            showMessage("Error", "La fecha no puede ser futura", Alert.AlertType.ERROR);
            return Optional.empty();
        }


        var hoy = LocalDate.now();
        var periodo = Period.between(dateBirthday, hoy);

        var edad = periodo.getYears();

        if (edad < 18) {
            showMessage("Error", "Debes ser mayor de 18 años", Alert.AlertType.ERROR);
            return Optional.empty();
        }

        // Validar edad máxima (120 años)
        if (edad > 100) {
            showMessage("Error", "Edad no válida", Alert.AlertType.ERROR);
            return Optional.empty();
        }

        var user = new User(username, password, fullName, email, dni, phone, dateBirthday);

        return Optional.of(user);

    }


}
