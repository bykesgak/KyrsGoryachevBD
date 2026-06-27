package controller;

import dao.LessonTypeDAO;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import model.LessonType;
import model.Session;

import java.sql.SQLException;

public class LessonTypeController {

    @FXML
    private Button addButton;

    @FXML
    private Button editButton;

    @FXML
    private Button deleteButton;

    @FXML
    private TableView<LessonType> table;

    @FXML
    private TableColumn<LessonType, Integer> idColumn;

    @FXML
    private TableColumn<LessonType, String> nameColumn;

    private final LessonTypeDAO dao = new LessonTypeDAO();

    @FXML
    public void initialize() {
        if (Session.currentUser == null ||
                !"ADMIN".equals(Session.currentUser.getRole())) {

            addButton.setDisable(true);
            editButton.setDisable(true);
            deleteButton.setDisable(true);
        }

        idColumn.setCellValueFactory(
                new PropertyValueFactory<>("lessonTypeId"));

        nameColumn.setCellValueFactory(
                new PropertyValueFactory<>("name"));

        loadLessonTypes();
    }

    @FXML
    public void loadLessonTypes() {

        try {

            table.setItems(
                    FXCollections.observableArrayList(
                            dao.getAllLessonTypes()));

        } catch (SQLException e) {
            showError("Не удалось загрузить виды занятий.");
        }
    }

    @FXML
    public void addLessonType() {

        TextInputDialog dialog = new TextInputDialog();

        dialog.setTitle("Добавление вида занятий");
        dialog.setHeaderText(null);
        dialog.setContentText("Название:");

        dialog.showAndWait().ifPresent(name -> {

            if (!name.trim().isEmpty()) {

                LessonType lessonType = new LessonType();
                lessonType.setName(name.trim());

                try {
                    dao.addLessonType(lessonType);
                    loadLessonTypes();
                } catch (SQLException e) {
                    showError("Не удалось добавить вид занятий.");
                }
            }
        });
    }

    @FXML
    public void editLessonType() {

        LessonType lessonType = table.getSelectionModel().getSelectedItem();

        if (lessonType == null) {
            showWarning("Выберите вид занятий.");
            return;
        }

        TextInputDialog dialog =
                new TextInputDialog(lessonType.getName());

        dialog.setTitle("Редактирование");
        dialog.setHeaderText(null);
        dialog.setContentText("Название:");

        dialog.showAndWait().ifPresent(name -> {

            if (!name.trim().isEmpty()) {

                lessonType.setName(name.trim());

                try {
                    dao.updateLessonType(lessonType);
                    loadLessonTypes();
                } catch (SQLException e) {
                    showError("Не удалось изменить вид занятий.");
                }
            }
        });
    }

    @FXML
    public void deleteLessonType() {

        LessonType lessonType = table.getSelectionModel().getSelectedItem();

        if (lessonType == null) {
            showWarning("Выберите вид занятий.");
            return;
        }

        Alert confirm =
                new Alert(Alert.AlertType.CONFIRMATION);

        confirm.setTitle("Удаление");
        confirm.setHeaderText(null);
        confirm.setContentText(
                "Удалить вид занятий \"" +
                        lessonType.getName() +
                        "\" ?");

        if (confirm.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {

            try {
                dao.deleteLessonType(lessonType.getLessonTypeId());
                loadLessonTypes();
            } catch (SQLException e) {
                showError("Не удалось удалить вид занятий.");
            }
        }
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
