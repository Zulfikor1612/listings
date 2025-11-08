class Vehicle {
    int passengers;       // количество пассажиров
    int wheels;           // число колёс
    private int maxspeed; // макс. скорость
    int burnup;           // расход топлива

    // конструктор класса Vehicle
    Vehicle(int passengers, int wheels, int maxspeed, int burnup) {
        this.passengers = passengers;
        this.wheels = wheels;
        this.maxspeed = maxspeed;
        this.burnup = burnup;
    } // Vehicle(int, int, int, int) constructor

    // расчёт пройденного пути
    double distance(double interval) {
        double val = this.maxspeed * interval;
        return val;
    } // distance(double) method
} // Vehicle class


class VehicleAccessDemo {

    public static void main(String[] args) {

        Vehicle ferrari = new Vehicle(2, 4, 360, 12);

        double distance = ferrari.distance(0.5);
        System.out.println("Ferrari за полчаса проедет " + distance + " км.");

        // Следующая команда вызовет ошибку компиляции!
        // Закомментируйте её.
        // System.out.println("Скорость Ferrari: " + ferrari.maxspeed + " км/ч");
    } // main(String[]) method
} // VehicleAccessDemo class