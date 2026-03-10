package Controllers;

import BankingApp.App;
import BankingApp.AppContext;
import Model.Account;
import Model.User;
import PATHZ.PATH;
import Scene.SceneManager;
import Service.AuthService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import Session.Session;

import java.util.Optional;

import static BankingApp.App.showMessage;

public class LoginController {


    private final AuthService authService = AppContext.getAuthService();

    @FXML
    private PasswordField txtPassword;

    @FXML
    private TextField txtUsername;
    @FXML
    void btnRegistro(ActionEvent event) {
        SceneManager.switchScenes(PATH.FXML_REGISTER,"Registro");
    }

    @FXML
    void btnSubmit(ActionEvent event) {
        login();

    }

// METHODS



    private void login() {
        String username = txtUsername.getText().trim();
        String password = txtPassword.getText().trim();

        boolean vF = validateFields(username, password);

        if (!vF) {
            return;
        }

        var authResult = authService.auth(username,password);


        if (authResult.isEmpty()) {
            App.showMessage("LOGIN", "FAILED", Alert.AlertType.ERROR);
            return;
        }


        Session.login(authResult.get());
        App.showMessage("LOGIN", "Success", Alert.AlertType.INFORMATION);
        SceneManager.switchScenes(PATH.FXML_DASHBOARD,"Banking Dashboard");

    }


    private boolean validateFields(String username, String password) {

        if (username.isBlank()) {
            App.showMessage("Error", "Username vacío", Alert.AlertType.ERROR);
            return false;
        }

        if (username.length() < 3) {
            App.showMessage("Error", "Username muy corto", Alert.AlertType.ERROR);
            return false;
        }

        if (password.isBlank()) {
            App.showMessage("Error", "Password vacío", Alert.AlertType.ERROR);
            return false;
        }

        if (password.length() < 4) {
            showMessage("Error", "Password muy corto", Alert.AlertType.ERROR);
            return false;
        }

        return true;
    }


    @FXML
    void initialize() {



    }


}
