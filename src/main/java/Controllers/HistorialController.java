package Controllers;

import BankingApp.App;
import BankingApp.AppContext;
import ENUMS.TransactionType;
import Model.Transaction;
import Model.User;
import PATHZ.PATH;
import Scene.SceneManager;
import Service.AccountService;
import Service.TransactionService;
import Session.Session;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDateTime;

public class HistorialController {



    private final AccountService accountService = AppContext.getAccountService();
    private final TransactionService transactionService = AppContext.getTransactionService();



    @FXML
    private TextField txtAccountNumber;
    @FXML
    private Label lblAccountNumber;
    @FXML
    public void handleClearFilter(ActionEvent actionEvent) {
    }
    @FXML
    public void handlePreviousPage(ActionEvent actionEvent) {
    }
    @FXML
    public void handleNextPage(ActionEvent actionEvent) {
    }

    @FXML
    void btnShowHistorial(ActionEvent event) {


        try  {
            showHistorial();

        } catch (IllegalStateException  ex) {
            App.showMessage("ERROR",ex.getMessage(), Alert.AlertType.ERROR);
        }

    }

    @FXML
    void btnVolverDashboard(ActionEvent event) {
        SceneManager.switchScenes(PATH.FXML_DASHBOARD,"Banking Dashboard");
    }



    @FXML
    private TableView<Transaction> tableViewTransactions;


    private void showHistorial() {
        var txtAccNum = txtAccountNumber.getText().trim();

        if(txtAccNum.isEmpty()) {
            App.showMessage("Error","NUMERO DE CUENTA VACIA", Alert.AlertType.ERROR);
            return;
        }

        configTableView(txtAccNum);


    }
     private void configTableView(String accountNumber) {


         var account = accountService
                 .searchAccNum(accountNumber)
                 .orElseThrow(() -> new IllegalArgumentException("Cuenta no encontrada"));

         var transactions = transactionService
                 .getTransactionListByAccount(account.getId());



         tableViewTransactions.getItems().clear();
         tableViewTransactions.getColumns().clear();


         TableColumn<Transaction,Long> colId =new TableColumn<>("Id");
         TableColumn<Transaction,Long> colFromAcc =new TableColumn<>("From Account");
         TableColumn<Transaction,Long> colToAcc =new TableColumn<>("To Account");
         TableColumn<Transaction, BigDecimal> colAmount =new TableColumn<>("Amount");
         TableColumn<Transaction, String> colType =new TableColumn<>("Type");
         TableColumn<Transaction,String> colDescription =new TableColumn<>("Description");
         TableColumn<Transaction, LocalDateTime> colCreated_at =new TableColumn<>("Created at");


         colId.setCellValueFactory(new PropertyValueFactory<>("id"));
         colFromAcc.setCellValueFactory(new PropertyValueFactory<>("from_account_id"));
         colToAcc.setCellValueFactory(new PropertyValueFactory<>("to_account_id"));
         colAmount.setCellValueFactory(new PropertyValueFactory<>("amount"));
         colType.setCellValueFactory(cellData ->
                 new SimpleStringProperty(cellData.getValue().getType().name()));
         colDescription.setCellValueFactory(new PropertyValueFactory<>("description"));
         colCreated_at.setCellValueFactory(new PropertyValueFactory<>("created_at"));


         tableViewTransactions.getColumns().addAll(
                 colId,
                 colFromAcc,
                 colToAcc,
                 colAmount,
                 colType,
                 colDescription,
                 colCreated_at
         );

         tableViewTransactions.getItems().addAll(transactions);

     }


    @FXML
    void initialize() {


    }

}
