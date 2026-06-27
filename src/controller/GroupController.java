package controller;

import model.Session;
import dao.GroupDAO;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import model.Direction;
import model.Group;
import model.Specialty;

import java.util.Optional;

public class GroupController {

    @FXML
    private TableView<Group> groupTable;

    @FXML
    private TableColumn<Group, Integer> idColumn;

    @FXML
    private TableColumn<Group, String> nameColumn;

    @FXML
    private TableColumn<Group, Integer> studentsColumn;

    @FXML
    private TableColumn<Group, String> specialtyColumn;

    @FXML
    private TableColumn<Group, String> directionColumn;

    @FXML
    private Button addButton;

    @FXML
    private Button editButton;

    @FXML
    private Button deleteButton;

    private final GroupDAO groupDAO = new GroupDAO();

    // =========================
    // INIT
    // =========================
    @FXML
    public void initialize() {
        if (Session.currentUser == null ||
                !"ADMIN".equals(Session.currentUser.getRole())) {

            addButton.setDisable(true);
            editButton.setDisable(true);
            deleteButton.setDisable(true);
        }

        idColumn.setCellValueFactory(new PropertyValueFactory<>("groupId"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        studentsColumn.setCellValueFactory(new PropertyValueFactory<>("studentsCount"));

        specialtyColumn.setCellValueFactory(cell ->
                new SimpleStringProperty(
                        cell.getValue().getSpecialty().getName()
                )
        );

        directionColumn.setCellValueFactory(cell ->
                new SimpleStringProperty(
                        cell.getValue().getDirection().getName()
                )
        );

        loadGroups();
    }

    // =========================
    // LOAD
    // =========================
    @FXML
    public void loadGroups() {
        groupTable.setItems(
                FXCollections.observableArrayList(
                        groupDAO.getAllGroups()
                )
        );
    }

    // =========================
    // ADD
    // =========================
    @FXML
    public void addGroup() {

        Dialog<Group> dialog = new Dialog<>();
        dialog.setTitle("Добавить группу");

        TextField nameField = new TextField();
        TextField countField = new TextField();
        TextField specialtyField = new TextField();
        TextField directionField = new TextField();

        VBox box = new VBox(10,
                new Label("Название"), nameField,
                new Label("Количество студентов"), countField,
                new Label("Specialty ID"), specialtyField,
                new Label("Direction ID"), directionField
        );

        dialog.getDialogPane().setContent(box);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        dialog.setResultConverter(btn -> {
            if (btn == ButtonType.OK) {

                Group g = new Group();

                g.setName(nameField.getText());
                g.setStudentsCount(Integer.parseInt(countField.getText()));

                Specialty s = new Specialty();
                s.setSpecialtyId(Integer.parseInt(specialtyField.getText()));

                Direction d = new Direction();
                d.setDirectionId(Integer.parseInt(directionField.getText()));

                g.setSpecialty(s);
                g.setDirection(d);

                return g;
            }
            return null;
        });

        Optional<Group> result = dialog.showAndWait();

        result.ifPresent(group -> {
            groupDAO.addGroup(group);
            loadGroups();
        });
    }

    // =========================
    // EDIT
    // =========================
    @FXML
    public void editGroup() {

        Group selected = groupTable.getSelectionModel().getSelectedItem();

        if (selected == null) return;

        Dialog<Group> dialog = new Dialog<>();
        dialog.setTitle("Редактировать группу");

        TextField nameField = new TextField(selected.getName());
        TextField countField = new TextField(String.valueOf(selected.getStudentsCount()));
        TextField specialtyField = new TextField(
                String.valueOf(selected.getSpecialty().getSpecialtyId())
        );
        TextField directionField = new TextField(
                String.valueOf(selected.getDirection().getDirectionId())
        );

        VBox box = new VBox(10,
                new Label("Название"), nameField,
                new Label("Количество студентов"), countField,
                new Label("Specialty ID"), specialtyField,
                new Label("Direction ID"), directionField
        );

        dialog.getDialogPane().setContent(box);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        dialog.setResultConverter(btn -> {
            if (btn == ButtonType.OK) {

                selected.setName(nameField.getText());
                selected.setStudentsCount(Integer.parseInt(countField.getText()));

                Specialty s = new Specialty();
                s.setSpecialtyId(Integer.parseInt(specialtyField.getText()));

                Direction d = new Direction();
                d.setDirectionId(Integer.parseInt(directionField.getText()));

                selected.setSpecialty(s);
                selected.setDirection(d);

                return selected;
            }
            return null;
        });

        Optional<Group> result = dialog.showAndWait();

        result.ifPresent(group -> {
            groupDAO.updateGroup(group);
            loadGroups();
        });
    }

    @FXML
    public void deleteGroup() {

        Group group = groupTable.getSelectionModel().getSelectedItem();

        if (group == null) return;

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setHeaderText("Удалить группу?");

        if (alert.showAndWait().isPresent()
                && alert.showAndWait().get() == ButtonType.OK) {

            groupDAO.deleteGroup(group.getGroupId());
            loadGroups();
        }
    }
}