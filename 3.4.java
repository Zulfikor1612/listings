class Vehicle {
    int passengers; // количество пассажиров
    int wheels;     // количество колёс
    int maxspeed;   // максимальная скорость
    int burnup;     // расход топлива

    // Объявляем метод, вычисляющий пройденный путь.
    // Метод принимает параметр interval — заданное время (в часах)
    // и не возвращает никакого значения (void)
    void distance(double interval) {
        double value = maxspeed * interval;
        System.out.println("Пройден путь, равный " + value + " км.");
    }
} // Vehicle class


class VehicleMethodDemo {
    public static void main(String[] args) {

        Vehicle car = new Vehicle();
        car.passengers = 2;
        car.wheels = 4;
        car.maxspeed = 130;
        car.burnup = 30;

        // другой экземпляр класса Vehicle
        Vehicle bus = new Vehicle();
        bus.passengers = 45;
        bus.wheels = 4;
        bus.maxspeed = 100;
        bus.burnup = 25;

        // расчёт пути, пройденного за 0.5 часа
        double time = 0.5;

        System.out.print("Автомобиль с " + car.passengers + " пассажирами ");
        car.distance(time);

        System.out.print("Автобус с " + bus.passengers + " пассажирами ");
        bus.distance(time);
    } // main(String[])
} // VehicleMethodDemo class