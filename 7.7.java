mport java.io.*;
import javax.xml.parsers.*;
import org.xml.sax.*;
import org.xml.sax.helpers.*;

class SaxPrint extends DefaultHandler {

// реализация методов-обработчиков событий, объявленных
// в классе DefaultHandler

    public void startDocument() throws SAXException {
        System.out.println("Начало документа");
    } // startDocument() method

    public void endDocument() throws SAXException {
        System.out.println("");
        System.out.println("Конец документа");
    } // endDocument() method

    public void startElement(String uri, String lName, String qName,
                             Attributes attribs)
            throws SAXException {
        // вывод имени узла
        System.out.println("");
        System.out.println("  Начало " + qName);

        // вывод атрибутов, если они есть
        if (attribs.getLength() > 0) {
            for (int i = 0; i < attribs.getLength(); i++) {
                System.out.println("    " + attribs.getQName(i) +
                                   " = " + attribs.getValue(i));
            }
        }
    } // startElement(uri, lName, qName, Attributes)

    public void endElement(String uri, String lName, String qName)
            throws SAXException {
        System.out.println(" Конец " + qName);
    } // endElement(uri, lName, qName).method

    public void characters(char[] data, int start, int length)
            throws SAXException {

        StringBuffer buf = new StringBuffer(length);
        buf.append(data, start, length);
        if (buf.toString().trim().length() > 0) {
            System.out.println(" " + buf);
        }
    } // characters(char[], start, length)

    public static void main(String[] args) {

        // утилита принимает один параметр: имя XML-файла
        if (args.length < 1) {
            System.out.println("Usage: java SaxPrint имя_файла_xml");
        }

        // далее, вероятно, идет разбор аргумента и запуск парсера...
    }
}
System.exit(0);
}

try {
    File docFile = new File("y:\test.xml");

    SAXParserFactory factory =
        SAXParserFactory.newInstance();
    SAXParser parser = factory.newSAXParser();

    parser.parse(docFile, new SaxPrint());

} catch(Exception ex) {
    System.out.println(ex);
}

} // main(String[]) method
} // SAXPrint class