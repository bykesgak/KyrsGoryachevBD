package controller;

import dao.TeacherDAO;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Session;
import model.Teacher;

public class TeacherController {

    @FXML
    private Button addButton;

    @FXML
    private Button editButton;

    @FXML
    private Button deleteButton;

    @FXML
    private TableView<Teacher> teacherTable;

    @FXML
    private TableColumn<Teacher, Integer> idColumn;

    @FXML
    private TableColumn<Teacher, String> lastNameColumn;

    @FXML
    private TableColumn<Teacher, String> firstNameColumn;

    @FXML
    private TableColumn<Teacher, String> middleNameColumn;

    @FXML
    private TableColumn<Teacher, String> phoneColumn;

    @FXML
    private TableColumn<Teacher, Integer> experienceColumn;

    private final TeacherDAO teacherDAO = new TeacherDAO();

    @FXML
    public void initialize() {
        if (Session.currentUser == null ||
                !"ADMIN".equals(Session.currentUser.getRole())) {
            addButton.setDisable(true);
            editButton.setDisable(true);
            deleteButton.setDisable(true);
        }

        idColumn.setCellValueFactory(new PropertyValueFactory<>("teacherId"));
        lastNameColumn.setCellValueFactory(new PropertyValueFactory<>("lastName"));
        firstNameColumn.setCellValueFactory(new PropertyValueFactory<>("firstName"));
        middleNameColumn.setCellValueFactory(new PropertyValueFactory<>("middleName"));
        phoneColumn.setCellValueFactory(new PropertyValueFactory<>("phone"));
        experienceColumn.setCellValueFactory(new PropertyValueFactory<>("experience"));

        loadTeachers();
    }

    @FXML
    public void loadTeachers() {
        teacherTable.setItems(FXCollections.observableArrayList(teacherDAO.getAllTeachers()));
    }

    @FXML
    public void addTeacher() {
        Teacher teacher = TeacherDialog.showDialog(null);
        if (teacher != null) {
            teacherDAO.addTeacher(teacher);
            loadTeachers();
        }
    }

    @FXML
    public void editTeacher() {
        Teacher teacher = teacherTable.getSelectionModel().getSelectedItem();
        if (teacher == null)
            return;
        Teacher edited = TeacherDialog.showDialog(teacher);
        if (edited != null) {
            teacherDAO.updateTeacher(edited);
            loadTeachers();
        }
    }

    @FXML
    public void deleteTeacher() {
        Teacher teacher = teacherTable.getSelectionModel().getSelectedItem();
        if (teacher == null)
            return;
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setHeaderText(null);
        alert.setContentText("Удалить преподавателя?");
        if (alert.showAndWait().isPresent() && alert.showAndWait().get() == ButtonType.OK) {
            teacherDAO.deleteTeacher(teacher.getTeacherId());
            loadTeachers();
        }
    }
}