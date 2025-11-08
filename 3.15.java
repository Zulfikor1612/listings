class Vehicle {
    int passengers;   // количество пассажиров
    private int wheels;   // число колёс
    private int maxspeed; // макс. скорость
    int burnup;           // расход топлива

    /** 
     * Конструктор без параметров, 
     * инициализирующий переменные стандартными значениями
     */
    Vehicle() {
        this.passengers = 4;
        this.wheels = 4;
        this.maxspeed = 160;
        this.burnup = 13;
    } // Vehicle() конструктор

    /**
     * Конструктор с параметрами, инициализирующий
     * переменные значениями, переданными при вызове
     */
    Vehicle(int passengers, int wheels, int maxspeed, int burnup) {
        this.passengers = passengers;
        this.wheels = wheels;
        this.maxspeed = maxspeed;
        this.burnup = burnup;
    } // Vehicle(int, int, int, int) конструктор
} // Vehicle class