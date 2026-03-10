package Controllers;

import BankingApp.App;
import BankingApp.AppContext;
import Exceptions.InsufficientBalanceException;
import Exceptions.MinimumTransactionDepositException;
import Exceptions.MinimumWithdrawalException;
import Model.User;
import PATHZ.PATH;
import Service.TransactionService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.*;
import Session.Session;
import Scene.SceneManager;

import java.math.BigDecimal;
import java.time.Year;
import java.util.Optional;

public class TransfersController {

    // Dependence Injection
    private final TransactionService transactionService = AppContext.getTransactionService();

    @FXML
    private Button limpiarButton;

    @FXML
    private Button transferirButton;

    @FXML
    private TextField txtAmount;

    @FXML
    private TextField txtCuentaDestino;

    @FXML
    private TextField txtCuentaOrigen;

    @FXML
    void btnClear(ActionEvent event) {
        clear();
    }

    @FXML
    void btnDashboard(ActionEvent event) {
        SceneManager.switchScenes(PATH.FXML_DASHBOARD,"Dashboard");
    }

    @FXML
    void btnTransferir(ActionEvent event) {

        try {

            transfer();
        } catch (IllegalArgumentException | IllegalStateException | MinimumWithdrawalException
                 | InsufficientBalanceException | MinimumTransactionDepositException ex) {
            App.showMessage("Error", ex.getMessage(), Alert.AlertType.ERROR);
        }
        clear();

    }



    private void transfer() {

        var txtFromAcc = txtCuentaOrigen.getText().trim();
        var txtToAcc = txtCuentaDestino.getText().trim();


        if (!validateFields(txtFromAcc, txtToAcc))
            return;

        double amountDouble;

        try {
            amountDouble = Double.parseDouble(txtAmount.getText().trim());

        } catch (NumberFormatException ex) {
            throw new IllegalStateException("Error en la conversion string a double");
        }


        var amount = BigDecimal.valueOf(amountDouble);


        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "¿Deseas realizar la transaccion?", ButtonType.YES, ButtonType.NO);

        alert.setTitle("TRANSACTION");


        Optional<ButtonType> result = alert.showAndWait();



        if(result.isPresent() && result.get() == ButtonType.YES) {

            transactionService.transfer(txtFromAcc,txtToAcc,amount);

            App.showMessage("SUCCESS","TRANSACTION SUCCESSFULLY .  \n " +
                    "Amount : " + amount, Alert.AlertType.INFORMATION);

        }


    }




    private boolean validateFields(String accFrom, String accTo) {

        if(accFrom.isEmpty()) {
            App.showMessage("Error","Field  vacio", Alert.AlertType.ERROR);
            return false;
        }

        if(accTo.isEmpty()) {
            App.showMessage("Error","Field vacio", Alert.AlertType.ERROR);
            return false;
        }

        if(txtAmount.getText().isEmpty()) {
            App.showMessage("Error","Field amount vacio", Alert.AlertType.ERROR);
            return false;
        }


        return true;
    }





    private void clear() {
        txtCuentaDestino.clear();
        txtCuentaOrigen.clear();
        txtAmount.clear();

    }






    @FXML
    void initialize() {

    }

}