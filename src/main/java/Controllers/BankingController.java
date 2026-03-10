package Controllers;

import BankingApp.App;
import BankingApp.AppContext;
import Exceptions.InsufficientBalanceException;
import Exceptions.MinimumWithdrawalException;
import Interfaces.AccountRepository;
import Model.Account;
import Model.User;
import PATHZ.PATH;
import Service.AccountService;
import Service.BankingService;
import Session.Session;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.*;
import Scene.SceneManager;

import java.math.BigDecimal;
import java.util.Optional;

public class BankingController {

    private final AccountService accountService = AppContext.getAccountService();


    @FXML
    private Label lblBalance;

    @FXML
    private TextField txtAccountBank;

    @FXML
    private Label lblName;

    @FXML
    private Label lblNumAccount;


    @FXML
    private TextField txtAmount;
    @FXML
    private TextField txtAmountDeposit;

    @FXML
    private TextField txtAmountRetirar;

    @FXML
    void btnApplyAccount(ActionEvent event) {
        searchAccount();

    }

    @FXML
    void btnDeposit(ActionEvent event) {

        try {
            deposit();
        } catch (IllegalArgumentException | IllegalStateException e) {
            App.showMessage("Error", e.getMessage(), Alert.AlertType.ERROR);
        }

        updateBalance();
        clear();

    }

    // Method deposit


    private void deposit() {

        double amount;
        var account = itemAcc();

        try {
            var amount_txt = txtAmountDeposit.getText().trim();
            amount = Double.parseDouble(amount_txt);
        } catch (NumberFormatException ex) {
             throw new IllegalStateException("Error de conversion String a Double");
        }

        var amount_deposit = BigDecimal.valueOf(amount);

        Alert alertDeposit = new Alert(Alert.AlertType.CONFIRMATION,"¿Deseas realizar el deposito?",
                ButtonType.YES,ButtonType.NO);

        alertDeposit.setTitle("DEPOSIT");

        Optional<ButtonType> result = alertDeposit.showAndWait();

        if(result.isPresent() && result.get() == ButtonType.YES) {

            accountService.deposit(account.getAccountNumber(),amount_deposit);
            App.showMessage("DEPOSIT","Deposit successfully completed", Alert.AlertType.INFORMATION);
        }



    }
    private Account itemAcc() {
        String numAcc = txtAccountBank.getText().trim();

        var acc_opt = accountService.searchAccNum(numAcc);

        return acc_opt.orElseThrow(()-> new IllegalArgumentException("Nose encontro la cuenta bancaria"));

    }


    private void clear() {
        txtAmountDeposit.clear();
        txtAmountRetirar.clear();
    }


    @FXML
    void btnDashboard(ActionEvent event) {
        SceneManager.switchScenes(PATH.FXML_DASHBOARD,"DASHBOARD");
    }

    @FXML
    void btnWithdraw(ActionEvent event) {
        try {
            retirar();
        } catch (InsufficientBalanceException | MinimumWithdrawalException | IllegalArgumentException ex) {
            App.showMessage("ERROR", ex.getMessage(), Alert.AlertType.ERROR);
        }
        updateBalance();
        clear();
    }

    // method withdraw

    private void retirar() {
         var account =  itemAcc();

         double amount;

         try {

             var amountTxt = txtAmountRetirar.getText().trim();
             amount = Double.parseDouble(amountTxt);

         } catch (NumberFormatException ex) {
             throw new IllegalArgumentException("Error no se puedo convertir");
         }

         var amountRetiro = BigDecimal.valueOf(amount);


        Alert alertWithDraw = new Alert(Alert.AlertType.CONFIRMATION,"¿Deseas realizar el retiro?",
                ButtonType.YES,ButtonType.NO);

        alertWithDraw.setTitle("WITHDRAW");

        Optional<ButtonType> result = alertWithDraw.showAndWait();

        if(result.isPresent() && result.get() == ButtonType.YES) {

            accountService.retirar(account.getAccountNumber(), amountRetiro);

            App.showMessage("Success", "Retiro completado de : " + amountRetiro, Alert.AlertType.INFORMATION);


        }


    }



    private void enableInfo() {
        lblNumAccount.setVisible(true);
        lblBalance.setVisible(true);


    }



    private void updateBalance() {
        var acc = itemAcc();

        lblBalance.setText("Saldo Disponible : " + acc.getBalance() );
    }
    private boolean validateTxt(String numAcc) {


        if (numAcc.isEmpty())
            return false;

        if (numAcc.length() < 4)
            return false;


        return true;
    }


    private void searchAccount() {


        String numAcc = txtAccountBank.getText().trim();
        if (!validateTxt(numAcc))
            return;


        var acc = accountService.searchAccNum(numAcc);

        if (acc.isEmpty()) {
            App.showMessage("Error", "Cuenta no existe", Alert.AlertType.ERROR);
            return;
        }


        var account = acc.get();


        enableInfo();
        lblNumAccount.setText("Cuenta : " + account.getAccountNumber());
        lblBalance.setText("Saldo Disponible " + account.getBalance());


    }


    private void enableDefault() {
        lblNumAccount.setVisible(false);
        lblBalance.setVisible(false);
    }


    @FXML
    void initialize() {

        User user = Session.getCurrentUser();
        enableDefault();
        ;
        lblName.setText("Titular : " + user.getFullName());

    }


}
