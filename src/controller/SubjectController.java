package controller;

import dao.SubjectDAO;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Subject;
import model.*;
public class SubjectController {
    @FXML
    private Button addButton;

    @FXML
    private Button editButton;

    @FXML
    private Button deleteButton;
    @FXML
    private TableView<Subject> table;

    @FXML
    private TableColumn<Subject, Integer> idColumn;

    @FXML
    private TableColumn<Subject, String> nameColumn;

    private final SubjectDAO dao = new SubjectDAO();

    @FXML
    public void initialize() {
        if (Session.currentUser == null ||
                !"ADMIN".equals(Session.currentUser.getRole())) {

            addButton.setDisable(true);
            editButton.setDisable(true);
            deleteButton.setDisable(true);
        }

        idColumn.setCellValueFactory(
                new PropertyValueFactory<>("subjectId"));

        nameColumn.setCellValueFactory(
                new PropertyValueFactory<>("name"));

        loadSubjects();
    }

    @FXML
    public void loadSubjects() {

        table.setItems(
                FXCollections.observableArrayList(
                        dao.getAllSubjects()));

    }

    @FXML
    public void addSubject() {

        TextInputDialog dialog = new TextInputDialog();

        dialog.setTitle("Добавление предмета");
        dialog.setHeaderText(null);
        dialog.setContentText("Название предмета:");

        dialog.showAndWait().ifPresent(name -> {

            if (!name.trim().isEmpty()) {

                Subject subject = new Subject();
                subject.setName(name);

                dao.addSubject(subject);

                loadSubjects();

            }

        });

    }

    @FXML
    public void editSubject() {

        Subject subject = table.getSelectionModel().getSelectedItem();

        if (subject == null) {

            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setHeaderText(null);
            alert.setContentText("Выберите предмет.");
            alert.showAndWait();

            return;

        }

        TextInputDialog dialog =
                new TextInputDialog(subject.getName());

        dialog.setTitle("Редактирование");
        dialog.setHeaderText(null);
        dialog.setContentText("Название предмета:");

        dialog.showAndWait().ifPresent(name -> {

            subject.setName(name);

            dao.updateSubject(subject);

            loadSubjects();

        });

    }

    @FXML
    public void deleteSubject() {

        Subject subject = table.getSelectionModel().getSelectedItem();

        if (subject == null) {

            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setHeaderText(null);
            alert.setContentText("Выберите предмет.");
            alert.showAndWait();

            return;

        }

        Alert confirm =
                new Alert(Alert.AlertType.CONFIRMATION);

        confirm.setTitle("Удаление");
        confirm.setHeaderText(null);
        confirm.setContentText(
                "Удалить предмет \"" +
                        subject.getName() +
                        "\" ?");

        if (confirm.showAndWait().get() == ButtonType.OK) {

            dao.deleteSubject(subject.getSubjectId());

            loadSubjects();

        }

    }

}