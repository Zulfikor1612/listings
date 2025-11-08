public class ExecProcess {

    public static void main(String[] args) {
        try {
            /* 
             * Запуск программы "Блокнот"
             * Работает в Windows
             */
            Runtime.getRuntime().exec("notepad.exe");
        } 
        catch (IOException ioe) {
            ioe.printStackTrace();
        }
    } // main ()
} // ExecProcess class