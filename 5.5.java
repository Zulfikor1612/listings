import java.io.File;

public class Example {
    public static void sameDateToDirFiles(String dir) {
        long modified = System.currentTimeMillis(); // текущее время (миллисекунды)

        File walkDir = new File(dir); // просматриваемая папка
        String[] dirList = walkDir.list(); // список элементов в папке
        if (dirList == null) return; // нет доступа или папка пуста

        // последовательный просмотр папки
        for (int i = 0; i < dirList.length; i++) {
            File f = new File(walkDir, dirList[i]);
            if (f.isDirectory()) {
                // элемент является также каталогом, осуществляется
                // рекурсивный вызов метода
                sameDateToDirFiles(f.getPath());
                continue;
            }
            // для файлов устанавливаем дату последнего изменения
            f.setLastModified(modified);
        }
    }
}