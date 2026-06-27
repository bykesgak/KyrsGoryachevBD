package controller;

import dao.UserDAO;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import model.Session;
import model.User;
import util.PasswordValidator;

public class ProfileController {

    @FXML private TextField loginField;
    @FXML private Label roleLabel;
    @FXML private PasswordField newPasswordField;
    @FXML private PasswordField confirmPasswordField;
    @FXML private Label messageLabel;

    private final UserDAO userDAO = new UserDAO();

    @FXML
    public void initialize() {
        User user = Session.currentUser;

        if (user == null) {
            loginField.setDisable(true);
            newPasswordField.setDisable(true);
            confirmPasswordField.setDisable(true);
            return;
        }

        loginField.setText(user.getLogin());
        roleLabel.setText(user.getRole());
    }

    @FXML
    public void save() {

        User user = Session.currentUser;
        if (user == null) {
            return;
        }

        String login = loginField.getText().trim();

        if (login.isEmpty()) {
            error("Логин не может быть пустым.");
            return;
        }

        String newPassword = newPasswordField.getText();
        String confirm = confirmPasswordField.getText();

        // пароль меняем только если поле заполнено
        boolean changePassword = !newPassword.isEmpty();

        if (changePassword) {

            if (!newPassword.equals(confirm)) {
                error("Пароли не совпадают.");
                return;
            }

            if (!PasswordValidator.isValid(newPassword)) {
                error("Слабый пароль (мин. 8 символов, заглавная, цифра, спецсимвол).");
                return;
            }
        }

        try {

            if (userDAO.loginExists(login, user.getUserId())) {
                error("Логин уже занят.");
                return;
            }

            user.setLogin(login);

            if (changePassword) {
                user.setPasswordHash(newPassword);
            }

            userDAO.update(user);

            newPasswordField.clear();
            confirmPasswordField.clear();

            messageLabel.setStyle("-fx-text-fill: green;");
            messageLabel.setText("Профиль сохранён.");

        } catch (Exception e) {
            error("Не удалось сохранить профиль.");
        }
    }

    private void error(String message) {
        messageLabel.setStyle("-fx-text-fill: red;");
        messageLabel.setText(message);
    }
}
