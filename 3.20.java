class Vehicle {
    // тело класса из примера 3.19
    int passengers; // количество пассажиров
    int wheels;     // количество колёс
    int maxspeed;   // максимальная скорость
    int burnup;     // расход топлива

    Vehicle(int passengers, int wheels, int maxspeed, int burnup) {
        this.passengers = passengers;
        this.wheels = wheels;
        this.maxspeed = maxspeed;
        this.burnup = burnup;
    }

    // новый метод
    public String toString() {
        return "Vehicle(passengers=" + passengers + ";"
             + "wheels=" + wheels + ";"
             + "maxspeed=" + maxspeed + ";"
             + "burnup=" + burnup
             + ")";
    }
} // class Vehicle

class Auto extends Vehicle {
    boolean sunroof; // наличие люка

    Auto(boolean sunroof) {
        this(4, 4, 200, 12, sunroof);
    } // Auto(boolean) constructor

    // конструктор подкласса Auto с 5 параметрами
    Auto(int f, int g, int h, int j, boolean sunroof) {
        super(f, g, h, j);
        this.sunroof = sunroof;
    } // Auto(int,int,int,int,boolean) constructor
} // class Auto

class VehicleOverrideDemo {

    public static void main(String[] args) {
        Vehicle v = new Vehicle(2, 2, 100, 9);
        Auto a = new Auto(2, 4, 180, 12, true);
        System.out.println("Vehicle.toString(): " + v.toString());
        System.out.println("Auto.toString(): " + a.toString());
    } // main(String[]) method
} // VehicleOverrideDemo class