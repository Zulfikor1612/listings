class Vehicle {
    int passengers; // количество пассажиров
    int wheels;     // число колёс
    int maxspeed;   // макс. скорость
    int burnup;     // расход топлива

    // конструктор
    Vehicle(int passengers, int wheels, int maxspeed, int burnup) {
        this.passengers = passengers;
        this.wheels = wheels;
        this.maxspeed = maxspeed;
        this.burnup = burnup;
    } // Vehicle(int, int, int, int) constructor

    // расчёт пройденного пути
    double distance(double interval) {
        double value = this.maxspeed * interval;
        return value;
    } // distance(double) method
} // Vehicle class