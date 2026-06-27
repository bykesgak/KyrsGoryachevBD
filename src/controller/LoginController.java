package controller;

import dao.UserDAO;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import model.Session;
import model.User;

public class LoginController {

    @FXML
    private TextField loginField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label messageLabel;

    @FXML
    public void login(ActionEvent event) {
        try {
            UserDAO dao = new UserDAO();
            User user = dao.login(loginField.getText(), passwordField.getText());
            if (user != null) {
                Session.currentUser = user;
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/main.fxml"));
                Stage stage = (Stage) loginField.getScene().getWindow();
                Scene scene = new Scene(loader.load());
                stage.setScene(scene);
                stage.show();
            } else {
                messageLabel.setText("Неверный логин или пароль");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void openRegister(ActionEvent event) throws Exception {
        Stage stage = (Stage) loginField.getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/register.fxml"));
        stage.setScene(new Scene(loader.load()));
    }
}