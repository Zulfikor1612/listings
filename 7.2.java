/* если будете копировать код в свою программу,
** не забудьте снабдить его блоком try...catch
** для перехвата исключений IOException */

File file = new File("file.bin");
InputStream is = new FileInputStream(file);
// получаем размер файла
long length = file.length();

/*
** Нельзя создать байтовый массив с количеством
** элементов большим, чем значение
** Integer.MAX_VALUE. Если размер файла в байтах больше
** этого значения, файл нельзя прочитать
*/
if (length > Integer.MAX_VALUE) {
    /* если размер файла слишком большой для чтения,
    ** будет сгенерировано исключение. */
    throw new IOException("Файл " + file.getName() + " слишком длинный!");
}

// создание массива для содержимого файла
byte[] bytes = new byte[(int)length];

// чтение байтов
int offset = 0;
int numRead = 0;
while (offset < bytes.length & 
       (numRead = is.read(bytes, offset, bytes.length - offset)) >= 0) {
    offset += numRead;
}

// Проверка, пройден ли файл до конца
if (offset < bytes.length) {
    throw new IOException("Не удалось прочитать файл " + 
                          file.getName() + " целиком.");
}
// закрытие потока чтения из файла
is.close();