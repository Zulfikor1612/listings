// классы Vehicle и Auto (примерно как в примере 3.20)
class Vehicle {
    private String name;

    public Vehicle() {
        this.name = "Vehicle";
    }

    // Переопределяемый метод toString()
    @Override
    public String toString() {
        return "Это объект класса Vehicle (name = " + name + ")";
    }
}

class Auto extends Vehicle {
    private boolean sport;

    // Конструктор принимает логическое значение, как в примере: new Auto(true)
    public Auto(boolean sport) {
        this.sport = sport;
    }

    @Override
    public String toString() {
        return "Это объект подкласса Auto" + (sport ? " (sport версия)" : " (обычная версия)");
    }
}

// Демонстрация полиморфизма
class PolyVehicleDemo {
    public static void main(String[] args) {
        Auto a = new Auto(true); // экземпляр подкласса Auto
        Vehicle v = new Vehicle(); // экземпляр класса Vehicle

        /*
         * поместим оба объекта в массив типа Vehicle.
         * Первый элемент массива pvd[0] будет содержать экземпляр подкласса Auto,
         * а второй - экземпляр класса Vehicle.
         */
        Vehicle[] pvd = { a, v };

        for (int i = 0; i < pvd.length; i++) {
            // динамический выбор версии переопределенного метода toString()
            System.out.println(pvd[i].toString());
        }
    }
}

