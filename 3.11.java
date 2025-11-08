class Vehicle {
    int passengers;        // количество пассажиров
    private int wheels;    // число колёс
    private int maxspeed;  // макс. скорость
    int burnup;            // расход топлива

    // конструктор класса Vehicle
    Vehicle(int passengers, int wheels, int maxspeed, int burnup) {
        this.passengers = passengers;
        this.setWheels(wheels);  // вызов метода записи (сеттер)
        this.maxspeed = maxspeed;
        this.burnup = burnup;
    } // Vehicle(int, int, int, int) constructor

    // расчёт пройденного пути
    double distance(double interval) {
        double val = this.maxspeed * interval;
        return val;
    } // distance(double) method

    // метод чтения значения maxspeed (геттер)
    int getMaxSpeed() {
        return this.maxspeed;
    }

    // метод чтения значения количества колёс (геттер)
    int getWheels() {
        return this.wheels;
    }

    // метод записи количества колёс (сеттер)
    void setWheels(int wheels) {
        // проверяем переданный параметр на корректность
        if (wheels < 1 || wheels > 24) {
            System.out.println("Неверно указано число колёс.");
            return;
        }
        this.wheels = wheels;
    }
} // Vehicle class


class VehicleGetSetMethod {

    public static void main(String[] args) {
        Vehicle ferrari = new Vehicle(2, -2, 360, 12); // передано неверное число колёс

        System.out.println("Макс скорость: " + ferrari.getMaxSpeed() + " км/ч");
        System.out.println("Число колёс: " + ferrari.getWheels());

        // Исправим значение с помощью сеттера
        ferrari.setWheels(4);
        System.out.println("Число колёс (повторно): " + ferrari.getWheels());
    } // main(String[]) method
} // VehicleGetSetMethod class
