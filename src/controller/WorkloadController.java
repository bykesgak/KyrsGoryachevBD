package controller;

import dao.*;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import model.*;

import java.util.List;
import java.util.Optional;

public class WorkloadController {

    @FXML private Button addButton;
    @FXML private Button editButton;
    @FXML private Button deleteButton;

    @FXML private TableView<Workload> workloadTable;

    @FXML private TableColumn<Workload, Integer> idColumn;
    @FXML private TableColumn<Workload, String> teacherColumn;
    @FXML private TableColumn<Workload, String> groupColumn;
    @FXML private TableColumn<Workload, String> subjectColumn;
    @FXML private TableColumn<Workload, String> lessonTypeColumn;
    @FXML private TableColumn<Workload, Integer> hoursColumn;

    private final WorkloadDAO workloadDAO = new WorkloadDAO();
    private final TeacherDAO teacherDAO = new TeacherDAO();
    private final GroupDAO groupDAO = new GroupDAO();
    private final SubjectDAO subjectDAO = new SubjectDAO();
    private final LessonTypeDAO lessonTypeDAO = new LessonTypeDAO();

    @FXML
    public void initialize() {
        if (Session.currentUser == null ||
                !"ADMIN".equals(Session.currentUser.getRole())) {

            addButton.setDisable(true);
            editButton.setDisable(true);
            deleteButton.setDisable(true);
        }

        idColumn.setCellValueFactory(
                new javafx.scene.control.cell.PropertyValueFactory<>("workloadId")
        );

        teacherColumn.setCellValueFactory(cell ->
                new SimpleStringProperty(
                        cell.getValue().getTeacher().getLastName()
                                + " "
                                + cell.getValue().getTeacher().getFirstName()
                )
        );

        groupColumn.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue().getGroup().getName())
        );

        subjectColumn.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue().getSubject().getName())
        );

        lessonTypeColumn.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue().getLessonType().getName())
        );

        hoursColumn.setCellValueFactory(
                new javafx.scene.control.cell.PropertyValueFactory<>("hoursCount")
        );

        loadWorkloads();
    }

    @FXML
    public void loadWorkloads() {
        try {
            workloadTable.setItems(
                    FXCollections.observableArrayList(
                            workloadDAO.getAllWorkloads()
                    )
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @FXML
    public void addWorkload() {

        Dialog<Workload> dialog = new Dialog<>();
        dialog.setTitle("Добавить нагрузку");

        ComboBox<Teacher> teacherBox = new ComboBox<>();
        teacherBox.setItems(FXCollections.observableArrayList(getTeachers()));

        ComboBox<Group> groupBox = new ComboBox<>();
        groupBox.setItems(FXCollections.observableArrayList(getGroups()));

        ComboBox<Subject> subjectBox = new ComboBox<>();
        subjectBox.setItems(FXCollections.observableArrayList(getSubjects()));

        ComboBox<LessonType> lessonTypeBox = new ComboBox<>();
        lessonTypeBox.setItems(FXCollections.observableArrayList(getLessonTypes()));

        TextField hoursField = new TextField();
        hoursField.setPromptText("Часы");

        VBox box = new VBox(10,
                new Label("Преподаватель"), teacherBox,
                new Label("Группа"), groupBox,
                new Label("Предмет"), subjectBox,
                new Label("Тип занятия"), lessonTypeBox,
                new Label("Часы"), hoursField
        );

        dialog.getDialogPane().setContent(box);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        dialog.setResultConverter(btn -> {

            if (btn == ButtonType.OK) {

                if (teacherBox.getValue() == null ||
                        groupBox.getValue() == null ||
                        subjectBox.getValue() == null ||
                        lessonTypeBox.getValue() == null) {
                    return null;
                }

                int hours;
                try {
                    hours = Integer.parseInt(hoursField.getText());
                } catch (Exception e) {
                    hours = 0;
                }

                Workload w = new Workload();
                w.setTeacher(teacherBox.getValue());
                w.setGroup(groupBox.getValue());
                w.setSubject(subjectBox.getValue());
                w.setLessonType(lessonTypeBox.getValue());
                w.setHoursCount(hours);

                return w;
            }

            return null;
        });

        Optional<Workload> result = dialog.showAndWait();

        result.ifPresent(w -> {
            try {
                workloadDAO.addWorkload(w);
                loadWorkloads();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
    @FXML
    public void editWorkload() {

        Workload selected = workloadTable.getSelectionModel().getSelectedItem();
        if (selected == null) return;

        Dialog<Workload> dialog = new Dialog<>();
        dialog.setTitle("Редактировать нагрузку");

        ComboBox<Teacher> teacherBox = new ComboBox<>();
        teacherBox.setItems(FXCollections.observableArrayList(getTeachers()));
        teacherBox.setValue(selected.getTeacher());

        ComboBox<Group> groupBox = new ComboBox<>();
        groupBox.setItems(FXCollections.observableArrayList(getGroups()));
        groupBox.setValue(selected.getGroup());

        ComboBox<Subject> subjectBox = new ComboBox<>();
        subjectBox.setItems(FXCollections.observableArrayList(getSubjects()));
        subjectBox.setValue(selected.getSubject());

        ComboBox<LessonType> lessonTypeBox = new ComboBox<>();
        lessonTypeBox.setItems(FXCollections.observableArrayList(getLessonTypes()));
        lessonTypeBox.setValue(selected.getLessonType());

        TextField hoursField =
                new TextField(String.valueOf(selected.getHoursCount()));

        VBox box = new VBox(10,
                new Label("Преподаватель"), teacherBox,
                new Label("Группа"), groupBox,
                new Label("Предмет"), subjectBox,
                new Label("Тип занятия"), lessonTypeBox,
                new Label("Часы"), hoursField
        );

        dialog.getDialogPane().setContent(box);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        dialog.setResultConverter(btn -> {

            if (btn == ButtonType.OK) {

                try {
                    selected.setHoursCount(Integer.parseInt(hoursField.getText()));
                } catch (Exception e) {
                    selected.setHoursCount(0);
                }

                selected.setTeacher(teacherBox.getValue());
                selected.setGroup(groupBox.getValue());
                selected.setSubject(subjectBox.getValue());
                selected.setLessonType(lessonTypeBox.getValue());

                return selected;
            }

            return null;
        });

        Optional<Workload> result = dialog.showAndWait();

        result.ifPresent(w -> {
            try {
                workloadDAO.updateWorkload(w);
                loadWorkloads();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }


    @FXML
    public void deleteWorkload() {

        Workload selected = workloadTable.getSelectionModel().getSelectedItem();
        if (selected == null) return;

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setHeaderText("Удалить нагрузку?");

        if (alert.showAndWait().isPresent()
                && alert.showAndWait().get() == ButtonType.OK) {

            try {
                workloadDAO.deleteWorkload(selected.getWorkloadId());
                loadWorkloads();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }



    private List<Teacher> getTeachers() {
        try { return teacherDAO.getAllTeachers(); }
        catch (Exception e) { return List.of(); }
    }

    private List<Group> getGroups() {
        try { return groupDAO.getAllGroups(); }
        catch (Exception e) { return List.of(); }
    }

    private List<Subject> getSubjects() {
        try { return subjectDAO.getAllSubjects(); }
        catch (Exception e) { return List.of(); }
    }

    private List<LessonType> getLessonTypes() {
        try { return lessonTypeDAO.getAllLessonTypes(); }
        catch (Exception e) { return List.of(); }
    }
}