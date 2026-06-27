package controller;

import dao.LessonTypeDAO;
import dao.RateDAO;
import dao.SubjectDAO;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import model.*;

import java.util.List;
import java.util.Optional;

public class RateController {

    @FXML private Button addButton;
    @FXML private Button editButton;
    @FXML private Button deleteButton;

    @FXML private TableView<Rate> rateTable;

    @FXML private TableColumn<Rate, Integer> idColumn;
    @FXML private TableColumn<Rate, String> subjectColumn;
    @FXML private TableColumn<Rate, String> lessonTypeColumn;
    @FXML private TableColumn<Rate, Double> hourCostColumn;

    private final RateDAO rateDAO = new RateDAO();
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
                new PropertyValueFactory<>("rateId"));

        subjectColumn.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue().getSubject().getName()));

        lessonTypeColumn.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue().getLessonType().getName()));

        hourCostColumn.setCellValueFactory(
                new PropertyValueFactory<>("hourCost"));

        loadRates();
    }

    @FXML
    public void loadRates() {
        try {
            rateTable.setItems(
                    FXCollections.observableArrayList(
                            rateDAO.getAllRates()));
        } catch (Exception e) {
            showError("Не удалось загрузить тарифы.");
        }
    }

    // ========================= ADD =========================
    @FXML
    public void addRate() {

        Dialog<Rate> dialog = new Dialog<>();
        dialog.setTitle("Добавить тариф");

        ComboBox<Subject> subjectBox = new ComboBox<>();
        subjectBox.setItems(FXCollections.observableArrayList(getSubjects()));

        ComboBox<LessonType> lessonTypeBox = new ComboBox<>();
        lessonTypeBox.setItems(FXCollections.observableArrayList(getLessonTypes()));

        TextField hourCostField = new TextField();
        hourCostField.setPromptText("Стоимость часа");

        VBox box = new VBox(10,
                new Label("Предмет"), subjectBox,
                new Label("Вид занятия"), lessonTypeBox,
                new Label("Стоимость часа"), hourCostField
        );

        dialog.getDialogPane().setContent(box);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        dialog.setResultConverter(btn -> {

            if (btn == ButtonType.OK) {

                if (subjectBox.getValue() == null ||
                        lessonTypeBox.getValue() == null) {
                    return null;
                }

                Rate rate = new Rate();
                rate.setSubject(subjectBox.getValue());
                rate.setLessonType(lessonTypeBox.getValue());
                rate.setHourCost(parseCost(hourCostField.getText()));

                return rate;
            }

            return null;
        });

        Optional<Rate> result = dialog.showAndWait();

        result.ifPresent(rate -> {
            try {
                rateDAO.addRate(rate);
                loadRates();
            } catch (Exception e) {
                showError("Не удалось добавить тариф.");
            }
        });
    }

    @FXML
    public void editRate() {

        Rate selected = rateTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showWarning("Выберите тариф.");
            return;
        }

        Dialog<Rate> dialog = new Dialog<>();
        dialog.setTitle("Редактировать тариф");

        ComboBox<Subject> subjectBox = new ComboBox<>();
        subjectBox.setItems(FXCollections.observableArrayList(getSubjects()));
        subjectBox.setValue(findSubject(subjectBox, selected.getSubject().getSubjectId()));

        ComboBox<LessonType> lessonTypeBox = new ComboBox<>();
        lessonTypeBox.setItems(FXCollections.observableArrayList(getLessonTypes()));
        lessonTypeBox.setValue(findLessonType(lessonTypeBox, selected.getLessonType().getLessonTypeId()));

        TextField hourCostField =
                new TextField(String.valueOf(selected.getHourCost()));

        VBox box = new VBox(10,
                new Label("Предмет"), subjectBox,
                new Label("Вид занятия"), lessonTypeBox,
                new Label("Стоимость часа"), hourCostField
        );

        dialog.getDialogPane().setContent(box);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        dialog.setResultConverter(btn -> {

            if (btn == ButtonType.OK) {

                if (subjectBox.getValue() == null ||
                        lessonTypeBox.getValue() == null) {
                    return null;
                }

                selected.setSubject(subjectBox.getValue());
                selected.setLessonType(lessonTypeBox.getValue());
                selected.setHourCost(parseCost(hourCostField.getText()));

                return selected;
            }

            return null;
        });

        Optional<Rate> result = dialog.showAndWait();

        result.ifPresent(rate -> {
            try {
                rateDAO.updateRate(rate);
                loadRates();
            } catch (Exception e) {
                showError("Не удалось изменить тариф.");
            }
        });
    }

    @FXML
    public void deleteRate() {

        Rate selected = rateTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showWarning("Выберите тариф.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Удаление");
        confirm.setHeaderText(null);
        confirm.setContentText(
                "Удалить тариф \"" +
                        selected.getSubject().getName() + " / " +
                        selected.getLessonType().getName() +
                        "\" ?");

        if (confirm.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            try {
                rateDAO.deleteRate(selected.getRateId());
                loadRates();
            } catch (Exception e) {
                showError("Не удалось удалить тариф.");
            }
        }
    }



    private double parseCost(String text) {
        try {
            return Double.parseDouble(text.trim().replace(',', '.'));
        } catch (Exception e) {
            return 0;
        }
    }

    private Subject findSubject(ComboBox<Subject> box, int id) {
        return box.getItems().stream()
                .filter(s -> s.getSubjectId() == id)
                .findFirst()
                .orElse(null);
    }

    private LessonType findLessonType(ComboBox<LessonType> box, int id) {
        return box.getItems().stream()
                .filter(lt -> lt.getLessonTypeId() == id)
                .findFirst()
                .orElse(null);
    }

    private List<Subject> getSubjects() {
        try { return subjectDAO.getAllSubjects(); }
        catch (Exception e) { return List.of(); }
    }

    private List<LessonType> getLessonTypes() {
        try { return lessonTypeDAO.getAllLessonTypes(); }
        catch (Exception e) { return List.of(); }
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
