class Vehicle {
    int passengers; // количество пассажиров
    int wheels;     // число колёс
    int maxspeed;   // макс. скорость
    int burnup;     // расход топлива

    // конструктор с параметрами
    Vehicle(int p, int w, int ms, int bu) {
        passengers = p;
        wheels = w;
        maxspeed = ms;
        burnup = bu;
    } // Vehicle(int, int, int, int)

    // расчёт длины пройденного пути
    double distance(double interval) {
        double value = maxspeed * interval;
        return value;
    } // distance(double)
} // Vehicle class


class VehicleConstrDemo {

    public static void main(String[] args) {

        Vehicle car = new Vehicle(2, 4, 130, 30);
        Vehicle bus = new Vehicle(45, 4, 120, 25);

        double interval = 1;
        double distanceCar = car.distance(interval);
        double distanceBus = bus.distance(interval);

        System.out.println("Автомобиль с " + car.passengers +
            " пассажирами проедет за 1 час " + distanceCar + " км.");
        System.out.println("Автобус с " + bus.passengers +
            " пассажирами проедет за 1 час " + distanceBus + " км.");
    } // main(String[]) method
} // VehicleConstrDemo class