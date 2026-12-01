package org.example.lab4_1fx.lab4_2;
/**
 * Производный класс Самолет.
 * Учитывает класс обслуживания (эконом/бизнес) и перевес багажа свыше 25 кг.
 *
 * @author Ваше Имя
 * @version 1.0
 */
public class Plane extends Transport {
    private String flightClass;
    private double baggageWeight;

    /**
     * Конструктор без параметров.
     */
    public Plane() {
        super();
        this.flightClass = "эконом";
        this.baggageWeight = 0;
    }

    /**
     * Конструктор с параметрами.
     *
     * @param name          название рейса/самолета
     * @param distance      расстояние перелета (км)
     * @param pricePerKm    базовая цена за 1 км
     * @param flightClass   класс обслуживания ("эконом" или "бизнес")
     * @param baggageWeight вес багажа в килограммах
     */
    public Plane(String name, double distance, double pricePerKm, String flightClass, double baggageWeight) {
        super(name, distance, pricePerKm);
        this.flightClass = flightClass;
        this.baggageWeight = baggageWeight;
    }

    /**
     * Возвращает класс обслуживания.
     * @return класс обслуживания
     */
    public String getFlightClass() { return flightClass; }

    /**
     * Устанавливает класс обслуживания.
     * @param flightClass класс обслуживания
     */
    public void setFlightClass(String flightClass) { this.flightClass = flightClass; }

    /**
     * Возвращает вес багажа.
     * @return вес багажа в кг
     */
    public double getBaggageWeight() { return baggageWeight; }

    /**
     * Устанавливает вес багажа.
     * @param baggageWeight вес багажа в кг
     */
    public void setBaggageWeight(double baggageWeight) { this.baggageWeight = baggageWeight; }

    /**
     * Переопределенный метод расчета стоимости перелета.
     * В бизнес-классе стоимость увеличивается на 30%, при багаже &gt; 25 кг — на 0,02 за каждый лишний кг.
     *
     * @return итоговая стоимость перелета
     */
    @Override
    public double calculateFare() {
        double baseFare = super.calculateFare();
        if (flightClass.equalsIgnoreCase("бизнес")) {
            baseFare *= 1.30;
        }
        if (baggageWeight > 25) {
            double extraWeight = baggageWeight - 25;
            baseFare += extraWeight * 0.02 * baseFare;
        }
        return baseFare;
    }

    /**
     * Формирует текстовое описание самолета.
     *
     * @return строка с информацией о рейсе
     */
    @Override
    public String toString() {
        return super.toString() + String.format("\nТип: Самолет\nКласс: %s\nВес багажа: %.1f кг",
                flightClass, baggageWeight);
    }
}

