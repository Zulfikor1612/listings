public static void deleteDir(String dirPath) {

    File walkDir = new File(dirPath); // удаляемая папка

    String[] dirList = walkDir.list(); // список элементов в папке

    for (int i = 0; i < dirList.length; i++) {
        File f = new File(dirList[i]);
        if (f.isDirectory()) {
            // если текущий элемент - папка
            deleteDir(f.getPath());
        }
        // текущий элемент - файл или уже пустая папка
        f.delete();
    }
    walkDir.delete();

} // deleteDir(String)