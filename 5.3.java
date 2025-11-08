import java.io.*;
import sun.misc.*;

public class Base64Demo {
    public static void main(String[] args) {

        /* программа должна быть запущена
         ** по крайней мере с одним параметром —
         ** строкой, подлежащей шифрованию */
        if (args.length == 0) {
            System.out.println("usage: Base64Demo text");
            System.exit(1);
        }

        // кодирование текста
        String text = args[0];
        BASE64Encoder enc = new BASE64Encoder();
        String encoded = enc.encode(text.getBytes());
        enc = null;

        // декодирование текста
        String decoded = null;
        try {
            BASE64Decoder dec = new BASE64Decoder();
            decoded = new String(dec.decodeBuffer(encoded));
            dec = null;
        } catch (IOException ioe) {
            ioe.printStackTrace();
        }

        // вывод результатов
        System.out.println("Закодировано:" + encoded);
        System.out.println("Декодировано:" + decoded);

        encoded = null;
        decoded = null;
    } // main
} // Base64Demo