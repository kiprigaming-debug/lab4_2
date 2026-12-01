package org.example.lab4_1fx.lab4_2;
/**
 * Базовый класс, описывающий транспортное средство и базовый расчет стоимости проезда.
 *
 * @author ПРИХОДЬКО К Д
 * @version 1.0
 */
public class Transport {
    protected String name;
    protected double distance;
    protected double pricePerKm;

    /**
     * Конструктор без параметров.
     */
    public Transport() {
        this.name = "Неизвестно";
        this.distance = 0;
        this.pricePerKm = 0;
    }

    /**
     * Конструктор с параметрами.
     *
     * @param name       название транспортного средства
     * @param distance   расстояние поездки в километрах
     * @param pricePerKm базовая стоимость за 1 километр
     */
    public Transport(String name, double distance, double pricePerKm) {
        this.name = name;
        this.distance = distance;
        this.pricePerKm = pricePerKm;
    }

    /**
     * Возвращает название транспорта.
     * @return название транспорта
     */
    public String getName() { return name; }

    /**
     * Устанавливает название транспорта.
     * @param name новое название транспорта
     */
    public void setName(String name) { this.name = name; }

    /**
     * Возвращает расстояние поездки.
     * @return расстояние в км
     */
    public double getDistance() { return distance; }

    /**
     * Устанавливает расстояние поездки.
     * @param distance расстояние в км
     */
    public void setDistance(double distance) { this.distance = distance; }

    /**
     * Возвращает цену за 1 км.
     * @return цена за 1 км
     */
    public double getPricePerKm() { return pricePerKm; }

    /**
     * Устанавливает цену за 1 км.
     * @param pricePerKm цена за 1 км
     */
    public void setPricePerKm(double pricePerKm) { this.pricePerKm = pricePerKm; }

    /**
     * Вычисляет базовую стоимость проезда.
     *
     * @return стоимость проезда
     */
    public double calculateFare() {
        return distance * pricePerKm;
    }

    /**
     * Формирует текстовое описание транспортного средства.
     *
     * @return строка с информацией об объекте
     */
    @Override
    public String toString() {
        return String.format("Транспорт: %s\nРасстояние: %.1f км\nЦена за 1 км: %.2f руб.",
                name, distance, pricePerKm);
    }
}
