package controller;

import dao.UserDAO;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import model.Session;
import model.User;
import util.PasswordValidator;

import java.util.List;
import java.util.Optional;

public class UserController {

    @FXML private TableView<User> userTable;
    @FXML private TableColumn<User, Integer> idColumn;
    @FXML private TableColumn<User, String> loginColumn;
    @FXML private TableColumn<User, String> roleColumn;

    private final UserDAO userDAO = new UserDAO();

    @FXML
    public void initialize() {

        idColumn.setCellValueFactory(
                new PropertyValueFactory<>("userId"));

        loginColumn.setCellValueFactory(
                new PropertyValueFactory<>("login"));

        roleColumn.setCellValueFactory(
                new PropertyValueFactory<>("role"));

        loadUsers();
    }

    @FXML
    public void loadUsers() {
        try {
            userTable.setItems(
                    FXCollections.observableArrayList(
                            userDAO.getAllUsers()));
        } catch (Exception e) {
            showError("Не удалось загрузить пользователей.");
        }
    }

    // ========================= ADD =========================
    @FXML
    public void addUser() {

        TextField loginField = new TextField();
        PasswordField passwordField = new PasswordField();
        PasswordField confirmField = new PasswordField();
        ComboBox<String> roleBox = roleComboBox();
        roleBox.setValue("USER");

        Optional<ButtonType> result =
                showUserDialog("Добавить пользователя",
                        loginField, passwordField, confirmField, roleBox, true);

        if (result.isEmpty() || result.get() != ButtonType.OK) {
            return;
        }

        String login = loginField.getText().trim();
        String password = passwordField.getText();

        if (login.isEmpty()) {
            showWarning("Логин не может быть пустым.");
            return;
        }

        if (!password.equals(confirmField.getText())) {
            showWarning("Пароли не совпадают.");
            return;
        }

        if (!PasswordValidator.isValid(password)) {
            showWarning("Слабый пароль (мин. 8 символов, заглавная, цифра, спецсимвол).");
            return;
        }

        try {
            if (userDAO.loginExists(login, 0)) {
                showWarning("Логин уже занят.");
                return;
            }

            User user = new User();
            user.setLogin(login);
            user.setPasswordHash(password);
            user.setRole(roleBox.getValue());

            userDAO.register(user);
            loadUsers();

        } catch (Exception e) {
            showError("Не удалось добавить пользователя.");
        }
    }


    @FXML
    public void editUser() {

        User selected = userTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showWarning("Выберите пользователя.");
            return;
        }

        boolean editingSelf =
                selected.getUserId() == Session.currentUser.getUserId();

        TextField loginField = new TextField(selected.getLogin());
        PasswordField passwordField = new PasswordField();
        PasswordField confirmField = new PasswordField();
        ComboBox<String> roleBox = roleComboBox();
        roleBox.setValue(selected.getRole());

        if (editingSelf) {
            roleBox.setDisable(true);
        }

        Optional<ButtonType> result =
                showUserDialog("Редактировать пользователя",
                        loginField, passwordField, confirmField, roleBox, false);

        if (result.isEmpty() || result.get() != ButtonType.OK) {
            return;
        }

        String login = loginField.getText().trim();
        String password = passwordField.getText();

        if (login.isEmpty()) {
            showWarning("Логин не может быть пустым.");
            return;
        }

        String role = editingSelf ? selected.getRole() : roleBox.getValue();

        boolean changePassword = !password.isEmpty();
        if (changePassword) {

            if (!password.equals(confirmField.getText())) {
                showWarning("Пароли не совпадают.");
                return;
            }

            if (!PasswordValidator.isValid(password)) {
                showWarning("Слабый пароль (мин. 8 символов, заглавная, цифра, спецсимвол).");
                return;
            }
        }

        try {
            if (userDAO.loginExists(login, selected.getUserId())) {
                showWarning("Логин уже занят.");
                return;
            }

            selected.setLogin(login);
            selected.setRole(role);
            if (changePassword) {
                selected.setPasswordHash(password);
            }

            userDAO.update(selected);

            if (selected.getUserId() == Session.currentUser.getUserId()) {
                Session.currentUser = selected;
            }

            loadUsers();

        } catch (Exception e) {
            showError("Не удалось изменить пользователя.");
        }
    }

    @FXML
    public void deleteUser() {

        User selected = userTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showWarning("Выберите пользователя.");
            return;
        }

        if (selected.getUserId() == Session.currentUser.getUserId()) {
            showWarning("Нельзя удалить самого себя.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Удаление");
        confirm.setHeaderText(null);
        confirm.setContentText(
                "Удалить пользователя \"" + selected.getLogin() + "\" ?");

        if (confirm.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            try {
                userDAO.delete(selected.getUserId());
                loadUsers();
            } catch (Exception e) {
                showError("Не удалось удалить пользователя.");
            }
        }
    }

    private ComboBox<String> roleComboBox() {
        ComboBox<String> box = new ComboBox<>();
        box.setItems(FXCollections.observableArrayList("USER", "ADMIN"));
        return box;
    }

    private Optional<ButtonType> showUserDialog(String title,
                                                TextField loginField,
                                                PasswordField passwordField,
                                                PasswordField confirmField,
                                                ComboBox<String> roleBox,
                                                boolean isNew) {

        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle(title);

        passwordField.setPromptText(
                isNew ? "Пароль" : "Новый пароль (пусто — не менять)");
        confirmField.setPromptText("Повторите пароль");

        VBox box = new VBox(10,
                new Label("Логин"), loginField,
                new Label("Пароль"), passwordField,
                new Label("Повторите пароль"), confirmField,
                new Label("Роль"), roleBox
        );

        dialog.getDialogPane().setContent(box);
        dialog.getDialogPane().getButtonTypes()
                .addAll(ButtonType.OK, ButtonType.CANCEL);

        return dialog.showAndWait();
    }

    private void showWarning(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
