package BankingApp;

import PATHZ.PATH;
import javafx.application.Application;
import javafx.scene.control.Alert;
import javafx.stage.Stage;
import Scene.SceneManager;


public class App extends Application {


    public static void main(String[] args) {
        launch();
    }

    @Override
    public void start(Stage stage) {
        SceneManager.init(stage);
        SceneManager.switchScenes(PATH.FXML_LOGIN, "LOGIN");
    }

    public static void showMessage(String title, String content, Alert.AlertType type) {
        var alert = new Alert(type);

        alert.setTitle(title);
        alert.setContentText(content);
        alert.showAndWait();
    }


}