package org.example.lab4_1fx.lab4_2;
/**
 * Производный класс Поезд.
 * Учитывает тип вагона (плацкарт, купе, СВ) и статус высокоскоростного поезда.
 *
 * @author Ваше Имя
 * @version 1.0
 */
public class Train extends Transport {
    private String carriageType;
    private boolean isHighSpeed;

    /**
     * Конструктор без параметров.
     */
    public Train() {
        super();
        this.carriageType = "плацкарт";
        this.isHighSpeed = false;
    }

    /**
     * Конструктор с параметрами.
     *
     * @param name         название поезда
     * @param distance     расстояние (км)
     * @param pricePerKm   цена за 1 км
     * @param carriageType тип вагона ("плацкарт", "купе", "СВ")
     * @param isHighSpeed  признак высокоскоростного поезда
     */
    public Train(String name, double distance, double pricePerKm, String carriageType, boolean isHighSpeed) {
        super(name, distance, pricePerKm);
        this.carriageType = carriageType;
        this.isHighSpeed = isHighSpeed;
    }

    /**
     * Возвращает тип вагона.
     * @return тип вагона
     */
    public String getCarriageType() { return carriageType; }

    /**
     * Устанавливает тип вагона.
     * @param carriageType тип вагона
     */
    public void setCarriageType(String carriageType) { this.carriageType = carriageType; }

    /**
     * Проверяет, является ли поезд высокоскоростным.
     * @return true, если высокоскоростной
     */
    public boolean isHighSpeed() { return isHighSpeed; }

    /**
     * Устанавливает признак высокоскоростного поезда.
     * @param highSpeed true, если высокоскоростной
     */
    public void setHighSpeed(boolean highSpeed) { isHighSpeed = highSpeed; }

    /**
     * Переопределенный метод расчета стоимости поездки на поезде.
     * Применяет коэффициенты типа вагона (купе — 1.5, СВ — 2.5) и надбавку 5% за высокую скорость.
     *
     * @return итоговая стоимость билета
     */
    @Override
    public double calculateFare() {
        double baseFare = super.calculateFare();
        double coefficient = 1.0;

        if (carriageType.equalsIgnoreCase("купе")) {
            coefficient = 1.5;
        } else if (carriageType.equalsIgnoreCase("СВ")) {
            coefficient = 2.5;
        }
        baseFare *= coefficient;

        if (isHighSpeed) {
            baseFare *= 1.05;
        }
        return baseFare;
    }

    /**
     * Формирует текстовое описание поезда.
     *
     * @return строка с информацией о поезде
     */
    @Override
    public String toString() {
        return super.toString() + String.format("\nТип: Поезд\nТип вагона: %s\nВысокоскоростной: %s",
                carriageType, isHighSpeed ? "Да" : "Нет");
    }
}
