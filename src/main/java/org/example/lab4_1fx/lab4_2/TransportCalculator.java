package org.example.lab4_1fx.lab4_2;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Графическое приложение JavaFX для расчета стоимости проезда на различных видах транспорта.
 * Реализует динамический полиморфизм и динамическое изменение формы ввода.
 *
 * @author Ваше Имя
 * @version 1.0
 */
public class TransportCalculator extends Application {

    private ComboBox<String> transportTypeComboBox;
    private TextField nameField, distanceField, pricePerKmField;
    private ComboBox<String> flightClassComboBox;
    private TextField baggageWeightField;
    private ComboBox<String> carriageTypeComboBox;
    private CheckBox highSpeedCheckBox;

    private VBox planeFields, trainFields;
    private TextArea resultArea;

    /**
     * Точка входа в графический интерфейс JavaFX.
     *
     * @param primaryStage главное окно приложения
     */
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Калькулятор стоимости проезда");

        createControls();

        VBox root = new VBox(10);
        root.setPadding(new Insets(15));
        root.setStyle("-fx-background-color: #f0f8ff;");

        // Главное меню: Файл (Новый расчет, Выход) и Справка (Об авторе)
        MenuBar menuBar = new MenuBar();
        Menu fileMenu = new Menu("Файл");
        MenuItem newCalculation = new MenuItem("Новый расчет");
        MenuItem exitItem = new MenuItem("Выход");
        newCalculation.setOnAction(e -> clearForm());
        exitItem.setOnAction(e -> System.exit(0));
        fileMenu.getItems().addAll(newCalculation, new SeparatorMenuItem(), exitItem);

        Menu aboutMenu = new Menu("Справка");
        MenuItem authorItem = new MenuItem("Об авторе");
        authorItem.setOnAction(e -> showAbout());
        aboutMenu.getItems().add(authorItem);

        menuBar.getMenus().addAll(fileMenu, aboutMenu);

        Label titleLabel = new Label("Расчет стоимости проезда");
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        GridPane inputGrid = createInputGrid();

        Button calculateButton = new Button("Рассчитать стоимость");
        calculateButton.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-weight: bold;");
        calculateButton.setOnAction(e -> calculateTotalFare());

        resultArea = new TextArea();
        resultArea.setEditable(false);
        resultArea.setPrefHeight(150);
        resultArea.setStyle("-fx-control-inner-background: #fffacd;");

        root.getChildren().addAll(menuBar, titleLabel, inputGrid, planeFields, trainFields, calculateButton, resultArea);

        Scene scene = new Scene(root, 480, 620);
        primaryStage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * Инициализирует элементы управления формы.
     */
    private void createControls() {
        transportTypeComboBox = new ComboBox<>();
        transportTypeComboBox.getItems().addAll("Обычный транспорт", "Самолет", "Поезд");
        transportTypeComboBox.setValue("Обычный транспорт");
        transportTypeComboBox.setOnAction(e -> toggleSpecialFields());

        nameField = new TextField();
        distanceField = new TextField();
        pricePerKmField = new TextField();

        flightClassComboBox = new ComboBox<>();
        flightClassComboBox.getItems().addAll("эконом", "бизнес");
        flightClassComboBox.setValue("эконом");
        baggageWeightField = new TextField();

        carriageTypeComboBox = new ComboBox<>();
        carriageTypeComboBox.getItems().addAll("плацкарт", "купе", "СВ");
        carriageTypeComboBox.setValue("плацкарт");
        highSpeedCheckBox = new CheckBox("Высокоскоростной поезд (+5%)");

        planeFields = createPlaneFields();
        trainFields = createTrainFields();

        toggleSpecialFields();
    }

    /**
     * Создает основную сетку ввода общих параметров транспорта.
     *
     * @return настроенный контейнер GridPane
     */
    private GridPane createInputGrid() {
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(10));
        grid.setStyle("-fx-background-color: #e8f4f8; -fx-border-color: #bdc3c7; -fx-border-radius: 5;");

        grid.add(new Label("Вид транспорта:"), 0, 0);
        grid.add(transportTypeComboBox, 1, 0);

        grid.add(new Label("Название:"), 0, 1);
        grid.add(nameField, 1, 1);

        grid.add(new Label("Расстояние (км):"), 0, 2);
        grid.add(distanceField, 1, 2);

        grid.add(new Label("Цена за 1 км (руб.):"), 0, 3);
        grid.add(pricePerKmField, 1, 3);

        return grid;
    }

    /**
     * Создает блок дополнительных полей для класса Самолет.
     *
     * @return контейнер VBox с полями самолета
     */
    private VBox createPlaneFields() {
        VBox box = new VBox(10);
        box.setPadding(new Insets(10));
        box.setStyle("-fx-background-color: #e8f6f3; -fx-border-color: #27ae60; -fx-border-radius: 5;");

        Label title = new Label("Параметры самолета");
        title.setStyle("-fx-font-weight: bold; -fx-text-fill: #27ae60;");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.add(new Label("Класс обслуживания:"), 0, 0);
        grid.add(flightClassComboBox, 1, 0);
        grid.add(new Label("Вес багажа (кг):"), 0, 1);
        grid.add(baggageWeightField, 1, 1);

        box.getChildren().addAll(title, grid);
        return box;
    }

    /**
     * Создает блок дополнительных полей для класса Поезд.
     *
     * @return контейнер VBox с полями поезда
     */
    private VBox createTrainFields() {
        VBox box = new VBox(10);
        box.setPadding(new Insets(10));
        box.setStyle("-fx-background-color: #fce4ec; -fx-border-color: #e91e63; -fx-border-radius: 5;");

        Label title = new Label("Параметры поезда");
        title.setStyle("-fx-font-weight: bold; -fx-text-fill: #e91e63;");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.add(new Label("Тип вагона:"), 0, 0);
        grid.add(carriageTypeComboBox, 1, 0);
        grid.add(highSpeedCheckBox, 0, 1, 2, 1);

        box.getChildren().addAll(title, grid);
        return box;
    }

    /**
     * Переключает видимость дополнительных блоков в зависимости от выбранного вида транспорта.
     */
    private void toggleSpecialFields() {
        String selected = transportTypeComboBox.getValue();
        boolean isPlane = selected.equals("Самолет");
        boolean isTrain = selected.equals("Поезд");

        planeFields.setVisible(isPlane);
        planeFields.setManaged(isPlane);

        trainFields.setVisible(isTrain);
        trainFields.setManaged(isTrain);
    }

    /**
     * Выполняет расчет стоимости проезда с использованием полиморфизма и выводит результат.
     */
    private void calculateTotalFare() {
        try {
            String name = nameField.getText().trim();
            if (name.isEmpty()) name = "Без названия";

            double distance = Double.parseDouble(distanceField.getText().replace(',', '.'));
            double pricePerKm = Double.parseDouble(pricePerKmField.getText().replace(',', '.'));

            if (distance <= 0 || pricePerKm <= 0) {
                showAlert("Ошибка", "Расстояние и цена должны быть больше нуля!");
                return;
            }

            Transport transport;
            String selectedType = transportTypeComboBox.getValue();

            switch (selectedType) {
                case "Самолет":
                    String fClass = flightClassComboBox.getValue();
                    double weight = Double.parseDouble(baggageWeightField.getText().replace(',', '.'));
                    if (weight < 0) {
                        showAlert("Ошибка", "Вес багажа не может быть отрицательным!");
                        return;
                    }
                    transport = new Plane(name, distance, pricePerKm, fClass, weight);
                    break;
                case "Поезд":
                    String cType = carriageTypeComboBox.getValue();
                    boolean highSpeed = highSpeedCheckBox.isSelected();
                    transport = new Train(name, distance, pricePerKm, cType, highSpeed);
                    break;
                default:
                    transport = new Transport(name, distance, pricePerKm);
                    break;
            }

            double totalFare = transport.calculateFare();
            resultArea.setText(transport + String.format("\n\nИтоговая стоимость проезда: %.2f руб.", totalFare));

        } catch (NumberFormatException e) {
            showAlert("Ошибка", "Проверьте правильность ввода числовых значений.");
        }
    }

    /**
     * Очищает все поля ввода и область результата (пункт меню "Новый расчет").
     */
    private void clearForm() {
        nameField.clear();
        distanceField.clear();
        pricePerKmField.clear();
        baggageWeightField.clear();
        flightClassComboBox.setValue("эконом");
        carriageTypeComboBox.setValue("плацкарт");
        highSpeedCheckBox.setSelected(false);
        resultArea.clear();
    }

    /**
     * Отображает окно с информацией об авторе (пункт меню "Об авторе").
     */
    private void showAbout() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Об авторе");
        alert.setHeaderText("Калькулятор стоимости проезда");
        alert.setContentText("Программа для расчета стоимости поездки на транспорте.\n\nРазработчик: ПРИХОДЬКО К Д");
        alert.showAndWait();
    }

/**
 * Показывает диалоговое окно с сообщением об ошибке.
 *
 * @param title   заголовок окна
 * @param message текст ошибки
 */
private void showAlert(String title, String message) {
    Alert alert = new Alert(Alert.AlertType.ERROR);
    alert.setTitle(title);
    alert.setHeaderText(null);
    alert.setContentText(message);
    alert.showAndWait();
}
    /**
     * Главный метод запуска приложения.
     *
     * @param args аргументы командной строки
     */
    public static void main(String[] args) {
        launch(args);
    }
}