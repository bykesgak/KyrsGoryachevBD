package controller;

import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import model.Teacher;

public class TeacherDialog {

    public static Teacher showDialog(Teacher teacher) {

        Dialog<Teacher> dialog = new Dialog<>();
        dialog.setTitle("Преподаватель");

        ButtonType saveButton =
                new ButtonType("Сохранить", ButtonBar.ButtonData.OK_DONE);

        dialog.getDialogPane().getButtonTypes().addAll(saveButton, ButtonType.CANCEL);

        TextField lastName = new TextField();
        TextField firstName = new TextField();
        TextField middleName = new TextField();
        TextField phone = new TextField();
        TextField experience = new TextField();

        if (teacher != null) {
            lastName.setText(teacher.getLastName());
            firstName.setText(teacher.getFirstName());
            middleName.setText(teacher.getMiddleName());
            phone.setText(teacher.getPhone());
            experience.setText(String.valueOf(teacher.getExperience()));
        }

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        grid.add(new Label("Фамилия"), 0, 0);
        grid.add(lastName, 1, 0);

        grid.add(new Label("Имя"), 0, 1);
        grid.add(firstName, 1, 1);

        grid.add(new Label("Отчество"), 0, 2);
        grid.add(middleName, 1, 2);

        grid.add(new Label("Телефон"), 0, 3);
        grid.add(phone, 1, 3);

        grid.add(new Label("Стаж"), 0, 4);
        grid.add(experience, 1, 4);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(button -> {

            if (button == saveButton) {

                if (lastName.getText().isBlank()
                        || firstName.getText().isBlank()) {
                    return null;
                }

                int exp;
                try {
                    exp = Integer.parseInt(experience.getText());
                } catch (Exception e) {
                    exp = 0; // безопасный fallback
                }

                Teacher t = (teacher == null) ? new Teacher() : teacher;

                t.setLastName(lastName.getText());
                t.setFirstName(firstName.getText());
                t.setMiddleName(middleName.getText());
                t.setPhone(phone.getText());
                t.setExperience(exp);

                return t;
            }

            return null;
        });

        return dialog.showAndWait().orElse(null);
    }
}