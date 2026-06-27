package controller;

import dao.UserDAO;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import model.User;
import util.PasswordValidator;

public class RegisterController {

    @FXML
    private TextField loginField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label messageLabel;

    @FXML
    public void register(ActionEvent event) {
        try {
            if (loginField.getText().isBlank() || passwordField.getText().isBlank()) {
                messageLabel.setText("Заполните все поля");
                return;
            }
            if (!PasswordValidator.isValid(passwordField.getText())) {
                messageLabel.setText("Слабый пароль");
                return;
            }
            User user = new User();
            user.setLogin(loginField.getText().trim());
            user.setPasswordHash(passwordField.getText().trim());
            user.setRole("USER");
            UserDAO dao = new UserDAO();
            dao.register(user);
            messageLabel.setText("Пользователь зарегистрирован");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void back(ActionEvent event) throws Exception {
        Stage stage = (Stage) loginField.getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/login.fxml"));
        stage.setScene(new Scene(loader.load()));
    }
}