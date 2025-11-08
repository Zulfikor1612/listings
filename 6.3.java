import java.io.*;

public class ReadInput {
    String cmd = null;
    Process proc = null;
    InputStream input = null;
    BufferedReader in = null;

    // Конструктор класса ReadInput
    // Может вызвать исключение IOException
    public ReadInput(String cmd) throws IOException {
        this.cmd = cmd;
        try {
            // Запуск процесса, заданного именем исполняемого файла
            proc = Runtime.getRuntime().exec(cmd);
            // Перехват его потока вывода
            input = proc.getInputStream();
            in = new BufferedReader(new InputStreamReader(input));
        } catch (IOException ioe) {
            throw ioe;
        }
    }

    // Метод, считывающий очередную строку вывода процесса
    public String readline() throws IOException {
        String line = in.readLine();
        // Проверка пустой строки
        while (line != null && (line.equals("") || line.equals("\r"))) {
            line = in.readLine();
        }
        return line;
    }

    // Закрытие запущенной программы
    public void close() {
        try {
            in.close();
            input.close();
            proc.destroy();
        } catch (IOException ioe) {
            ioe.printStackTrace();
        } finally {
            in = null;
            input = null;
            proc = null;
        }
    }

    public static void main(String[] args) {
        String cmd = null;
        ReadInput ri = null;

        // Если аргумент командной строки не указан — запускаем ping localhost
        if (args.length == 0)
            cmd = "ping localhost";
        else
            cmd = args[0];

        try {
            ri = new ReadInput(cmd);
            String line = null;

            // Вывод каждой строки на экран
            while ((line = ri.readline()) != null) {
                if (!line.equals(""))
                    System.out.println("java> " + line);
            }

        } catch (IOException ioe) {
            ioe.printStackTrace();
        } finally {
            if (ri != null) ri.close();
        }
    } // main()
} // readinput class