public class ForStatementDemo {

    public static void main(String[] args) {

        int count;

        for (count = 0; count < 5; count = count + 1)
            System.out.println("Переменная count равна " + count);

        System.out.println("Цикл окончен");
    }
}