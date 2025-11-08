// базовый класс Vehicle
class Vehicle {
    // максимальная скорость (км/ч)
    double maxSpeed;

    // конструктор без параметров
    Vehicle() {
        maxSpeed = 120.0; // значение по умолчанию
    }

    // возвращает максимальную скорость
    double getMaxSpeed() {
        return maxSpeed;
    }

    // путь, пройденный за заданное время (часы)
    double distance(double hours) {
        return maxSpeed * hours;
    }
} // Vehicle class

// подкласс (потомок) Auto базового класса Vehicle
class Auto extends Vehicle {
    boolean sunroof; // наличие люка
} // Auto class

public class ExtendsVehicleDemo {
    public static void main(String[] args) {
        // создание объекта подкласса Auto
        Auto bmw = new Auto();
        bmw.sunroof = true; // люк есть

        // пример обращения к методам и переменным
        System.out.println("Путь, пройденный за 1.5 часа: " + bmw.distance(1.5) + " км.");
        System.out.println("Max.скорость: " + bmw.getMaxSpeed() + " км/ч.");
        System.out.println("Наличие люка: " + bmw.sunroof);
    } // main
} // ExtendsVehicleDemo class
Отправь мне этот код как предыдущий
