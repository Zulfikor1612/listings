class SimpleVehicle { // упрощённый вариант класса Vehicle
    int passengers;
}

class RefTypes {
    public static void main(String[] args) {

        SimpleVehicle car1, car2; // две ссылки на объект типа SimpleVehicle

        car1 = new SimpleVehicle(); // создан объект и ссылка на него

        car1.passengers = 25; // задаём количество пассажиров

        // обе переменные ссылаются на один объект
        car2 = car1;

        // докажем это:
        System.out.println("Количество пассажиров car2 равно " + car2.passengers);

        car2.passengers = 50; // car1 и car2 — это один и тот же объект,
                              // так что теперь car1.passengers стало равно 50

        System.out.println("Количество пассажиров car1 равно " + car1.passengers);
    } // main(String[]) method
} // RefTypes class