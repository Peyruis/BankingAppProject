package Controllers;

import BankingApp.App;
import BankingApp.AppContext;
import ENUMS.AccType;

import Model.User;
import PATHZ.PATH;
import Scene.SceneManager;
import Service.AccountService;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import Session.Session;
import java.math.BigDecimal;

public class CreateAccountController {


    private static final AccountService accountService = AppContext.getAccountService();



    @FXML
    private Button btnCancel;

    @FXML
    private Button btnCreateAccount;

    @FXML
    private ComboBox<String> cmbAccountType;

    @FXML
    private ComboBox<String> cmbTypeMoney;

    @FXML
    private Label lblAccountInfo;


    @FXML
    private Label lblDniUser;

    @FXML
    private Label lblMessage;

    @FXML
    private Label lblUserFullName;


    @FXML
    private Label lblUsername;

    @FXML
    private TextField txtInitialDeposit;


    @FXML
    void handleCancel(ActionEvent event) {

    }

    @FXML
    void handleCreateAccount(ActionEvent event) {


        createAcc();
    }



    private void createAcc() {


        String value = txtInitialDeposit.getText().trim();

        var accType = cmbAccountType.getValue();


        if(!validateForms(value,accType)) {
            return;
        }




        var amountInitial = BigDecimal.valueOf(Double.parseDouble(value));



        var account = accountService.createAccount(accType,amountInitial);

        StringBuilder stringBuilder = new StringBuilder(account.toString());


        App.showMessage("User Created ", "Cuenta bancaria creada  \n" +
                stringBuilder, Alert.AlertType.INFORMATION);


    }

    private boolean validateForms(String initialDeposit, String accType) {

        if(initialDeposit.isEmpty()) {
            App.showMessage("Error","", Alert.AlertType.ERROR);
            return false;
        }

        if(accType.isEmpty()) {
            return false;
        }

        return true;



    }

    @FXML
    void btnVolverDashboard(ActionEvent event) {


        SceneManager.switchScenes(PATH.FXML_DASHBOARD,"Banking Dashboard");

    }


    private void showInfo(User user) {
        lblUserFullName.setText("Nombre del titular : " + user.getFullName());
        lblDniUser.setText("DNI : " + user.getDni());
    }



    @FXML
    void initialize() {

        var user = Session.getCurrentUser();
        showInfo(user);


        lblAccountInfo.setText("Informacion adicional de la cuenta bancaria");



    }

}
