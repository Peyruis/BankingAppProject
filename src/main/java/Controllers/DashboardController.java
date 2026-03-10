package Controllers;

import Model.User;
import PATHZ.PATH;
import Scene.SceneManager;
import Session.Session;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class DashboardController {


    @FXML
    private Label lblUser;

    @FXML
    private Label lblBalance;

    @FXML
    private Label lblId;

    @FXML
    private Label lblUltimoAcceso;
    @FXML
    private RadioButton rbtnBalanceId;

    @FXML
    void rbtnBalance(ActionEvent event) {

    }
    @FXML
    void btnCreateAccount(ActionEvent event) {
        SceneManager.switchScenes(PATH.FXML_CREATE_ACCOUNT,"CREATE ACCOUNT BANKING");
    }

    @FXML
    private TableView<User> tableViewUser;

    @FXML
    void btnHistorial(ActionEvent event) {
         SceneManager.switchScenes(PATH.FXML_HISTORIAL,"Banking History");
    }
    @FXML
    void btnOperations(ActionEvent event) {
        SceneManager.switchScenes(PATH.FXML_BANKING,"Banking Operations");
    }

    @FXML
    void btnTransfers(ActionEvent event) {
        SceneManager.switchScenes(PATH.FXML_TRANSFERS,"Transfers");
    }

    @FXML
    void btnSalir(ActionEvent event) {
        SceneManager.switchScenes(PATH.FXML_LOGIN,"Login");
    }


    private final DateTimeFormatter dateFormatter =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");


    private void configurarTableViewSimple(User user) {

        tableViewUser.getItems().clear();
        tableViewUser.getColumns().clear();

        TableColumn<User, Long> colId = new TableColumn<>("ID");
        TableColumn<User, String> colUsername = new TableColumn<>("Username");
        TableColumn<User, String> colPassword = new TableColumn<>("Password");


        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colUsername.setCellValueFactory(new PropertyValueFactory<>("username"));
        colPassword.setCellValueFactory(new PropertyValueFactory<>("passwordHash"));

        colId.setMinWidth(150);
        colUsername.setMinWidth(150);
        colPassword.setMinWidth(150);


        tableViewUser.getColumns().addAll(colId, colUsername, colPassword);

        tableViewUser.getItems().add(user);
    }


    private void initValuesUser() {

        var user = Session.getCurrentUser();

        lblUser.setText("User : " + user.getUsername());
        lblId.setText("ID : " + user.getId());
        lblBalance.setVisible(false);


    }









    @FXML
    void initialize() {
        var user = Session.getCurrentUser();
        configurarTableViewSimple(user);

        initValuesUser();


    }




}
