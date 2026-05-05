package ru.kafpin.lb5;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.*;

public class Controller {
    @FXML
    private TextArea text_f;
    @FXML
    private TextField filter;

    // Параметры подключения к PostgreSQL
    private static final String URL = "jdbc:postgresql://localhost:5432/localbd";
    private static final String LOGIN = "postgres";
    private static final String PASSWORD = "123";

    @FXML
    void click_but(ActionEvent event) {
        String query = "SELECT nameobj, studentid, teacherid, score FROM exams";
        executeQueryAndDisplay(query, "Все записи");
    }

    @FXML
    void click_filter(ActionEvent event) {
        String filterValue = filter.getText().trim();
        if (filterValue.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Предупреждение");
            alert.setHeaderText(null);
            alert.setContentText("Введите название предмета для фильтрации.");
            alert.showAndWait();
            return;
        }
        String query = "SELECT nameobj, studentid, teacherid, score FROM exams WHERE nameobj = ?";
        executeParameterizedQuery(query, filterValue, "Фильтрация");
    }

    @FXML
    void click_add(ActionEvent event) {
        Note note = new Note();
        try {
            showAddDialog(note);
        } catch (IOException e) {
            showError("Ошибка открытия окна добавления: " + e.getMessage());
            return;
        }

        if (!note.getNameObj().isEmpty() && !note.getStudentId().isEmpty() && !note.getTeacherId().isEmpty()) {
            String insertSQL = "INSERT INTO exams(nameobj, studentid, teacherid, score) VALUES (?, ?, ?, ?)";
            try (Connection connection = DriverManager.getConnection(URL, LOGIN, PASSWORD);
                 PreparedStatement pstmt = connection.prepareStatement(insertSQL)) {

                pstmt.setString(1, note.getNameObj());
                pstmt.setString(2, note.getStudentId());
                pstmt.setString(3, note.getTeacherId());
                pstmt.setInt(4, note.getScore());

                int rows = pstmt.executeUpdate();
                showInfo("Добавлено записей: " + rows);

                // Обновляем отображение всех записей
                click_but(null);
            } catch (SQLException e) {
                showError("Ошибка добавления записи: " + e.getMessage());
            }
        }
    }

    @FXML
    void click_delete(ActionEvent event) {
        String filterValue = filter.getText().trim();
        if (filterValue.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Предупреждение");
            alert.setHeaderText(null);
            alert.setContentText("Введите название предмета для удаления записей.");
            alert.showAndWait();
            return;
        }

        String deleteSQL = "DELETE FROM exams WHERE nameobj = ?";
        try (Connection connection = DriverManager.getConnection(URL, LOGIN, PASSWORD);
             PreparedStatement pstmt = connection.prepareStatement(deleteSQL)) {

            pstmt.setString(1, filterValue);
            int rows = pstmt.executeUpdate();
            showInfo("Удалено записей: " + rows);

            // Обновляем отображение
            click_but(null);
        } catch (SQLException e) {
            showError("Ошибка удаления записей: " + e.getMessage());
        }
    }

    private void executeQueryAndDisplay(String query, String operationName) {
        text_f.clear();
        try (Connection connection = DriverManager.getConnection(URL, LOGIN, PASSWORD);
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(query)) {

            int count = 0;
            while (resultSet.next()) {
                String nameobj = resultSet.getString("nameobj");
                String studentid = resultSet.getString("studentid");
                String teacherid = resultSet.getString("teacherid");
                int score = resultSet.getInt("score");
                text_f.appendText(String.format("Предмет: %s, Студент: %s, Преподаватель: %s, Оценка: %d%n",
                        nameobj, studentid, teacherid, score));
                count++;
            }
            if (count == 0) {
                text_f.setText("Нет данных для отображения.");
            }
            showInfo(operationName + ": найдено записей - " + count);
        } catch (SQLException e) {
            showError("Ошибка выполнения запроса: " + e.getMessage());
        }
    }

    private void executeParameterizedQuery(String query, String param, String operationName) {
        text_f.clear();
        try (Connection connection = DriverManager.getConnection(URL, LOGIN, PASSWORD);
             PreparedStatement pstmt = connection.prepareStatement(query)) {

            pstmt.setString(1, param);
            try (ResultSet resultSet = pstmt.executeQuery()) {
                int count = 0;
                while (resultSet.next()) {
                    String nameobj = resultSet.getString("nameobj");
                    String studentid = resultSet.getString("studentid");
                    String teacherid = resultSet.getString("teacherid");
                    int score = resultSet.getInt("score");
                    text_f.appendText(String.format("Предмет: %s, Студент: %s, Преподаватель: %s, Оценка: %d%n",
                            nameobj, studentid, teacherid, score));
                    count++;
                }
                if (count == 0) {
                    text_f.setText("Записи не найдены.");
                }
                showInfo(operationName + ": найдено записей - " + count);
            }
        } catch (SQLException e) {
            showError("Ошибка выполнения запроса: " + e.getMessage());
        }
    }

    private void showAddDialog(Note note) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("add-view.fxml"));
        Parent root = loader.load();

        Stage addStage = new Stage();
        addStage.setTitle("Добавление записи об экзамене");
        addStage.initModality(Modality.APPLICATION_MODAL);
        addStage.initOwner(Application.getStage());

        Scene scene = new Scene(root);
        addStage.setScene(scene);

        AddController controller = loader.getController();
        controller.setDialogStage(addStage);
        controller.setNote(note);

        addStage.showAndWait();
    }

    private void showInfo(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Информация");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Ошибка");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}