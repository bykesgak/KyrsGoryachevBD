package controller;

import javafx.scene.control.Button;
import model.Session;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.io.IOException;

public class MainController {

    @FXML
    private Label welcomeLabel;

    @FXML
    private StackPane contentPane;

    @FXML
    private Button usersButton;

    @FXML
    public void initialize() {
        boolean isAdmin = Session.currentUser != null && "ADMIN".equals(Session.currentUser.getRole());
        if (Session.currentUser != null) {
            welcomeLabel.setText("Добро пожаловать, " + Session.currentUser.getLogin() + "!");
        } else {
            welcomeLabel.setText("Добро пожаловать!");
        }
        usersButton.setVisible(isAdmin);
        usersButton.setManaged(isAdmin);
        openTeachers();
    }

    @FXML
    private void openUsers() {
        loadPage("/view/users.fxml");
    }

    @FXML
    private void openTeachers() {
        loadPage("/view/teachers.fxml");
    }

    @FXML
    private void openGroups() {
        loadPage("/view/groups.fxml");
    }

    @FXML
    private void openSubjects() {
        loadPage("/view/subjects.fxml");
    }

    @FXML
    private void openLessonTypes() {
        loadPage("/view/lessonTypes.fxml");
    }

    @FXML
    private void openRates() {
        loadPage("/view/rates.fxml");
    }

    @FXML
    private void openWorkloads() {
        loadPage("/view/workloads.fxml");
    }

    @FXML
    private void openProfile() {
        loadPage("/view/profile.fxml");
    }

    @FXML
    private void logout() {
        Session.currentUser = null;
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/login.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) welcomeLabel.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadPage(String fxml) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxml));
            Parent root = loader.load();
            contentPane.getChildren().setAll(root);
        } catch (IOException e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText("Ошибка");
            alert.setContentText("Не удалось открыть: " + fxml);
            alert.showAndWait();
        }
    }
}