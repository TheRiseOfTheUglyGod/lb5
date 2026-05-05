package ru.kafpin.lb5;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class AddController {
    @FXML
    private TextField obj_f;
    @FXML
    private TextField score_f;
    @FXML
    private TextField student_f;
    @FXML
    private TextField teacher_f;

    private Stage dialogStage;
    private Note note;

    @FXML
    void click_cancel(ActionEvent event) {
        dialogStage.close();
    }

    @FXML
    void click_ok(ActionEvent event) {
        if (isInputValid()) {
            note.setNameObj(obj_f.getText().trim());
            note.setStudentId(student_f.getText().trim());
            note.setTeacherId(teacher_f.getText().trim());
            note.setScore(Integer.parseInt(score_f.getText().trim()));
            dialogStage.close();
        }
    }

    private boolean isInputValid() {
        String errorMessage = "";
        if (obj_f.getText() == null || obj_f.getText().trim().isEmpty()) {
            errorMessage += "Поле 'Предмет' не может быть пустым!\n";
        }
        if (student_f.getText() == null || student_f.getText().trim().isEmpty()) {
            errorMessage += "Поле 'ID студента' не может быть пустым!\n";
        }
        if (teacher_f.getText() == null || teacher_f.getText().trim().isEmpty()) {
            errorMessage += "Поле 'ID преподавателя' не может быть пустым!\n";
        }
        if (score_f.getText() == null || score_f.getText().trim().isEmpty()) {
            errorMessage += "Поле 'Оценка' не может быть пустым!\n";
        } else {
            try {
                int score = Integer.parseInt(score_f.getText().trim());
                if (score < 2 || score > 5) {
                    errorMessage += "Оценка должна быть от 2 до 5!\n";
                }
            } catch (NumberFormatException e) {
                errorMessage += "Оценка должна быть целым числом!\n";
            }
        }

        if (errorMessage.isEmpty()) {
            return true;
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Ошибка ввода");
            alert.setHeaderText("Пожалуйста, исправьте неверные поля");
            alert.setContentText(errorMessage);
            alert.showAndWait();
            return false;
        }
    }

    public void setDialogStage(Stage dialogStage) {
        this.dialogStage = dialogStage;
    }

    public void setNote(Note note) {
        this.note = note;
    }
}