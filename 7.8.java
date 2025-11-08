class Transform {
    public static void main(String[] args) {

        // утилита принимает два параметра:
        // имя XML-файла и имя файла с таблицей стилей
        if (args.length < 1) {
            System.out.println("Usage: java
                Transform имя_файла_xsl имя_файла_xml");
            System.exit(0);
        }

        File xslFile = new File(args[0]); // XSL-таблица
        File xmlFile = new File(args[1]); // исходный XML-документ

        // создание входных и выходного потока
        StreamSource xslSource = new StreamSource(xslFile);
        StreamSource xmlSource = new StreamSource(xmlFile);
        StreamResult outResult = new StreamResult(System.out);

        try {
            // получение фабрики и трансформатора
            TransformerFactory factory =
                TransformerFactory.newInstance();
            Transformer transformer =
                factory.newTransformer(xslSource);

            // трансформация XML-документа.
            transformer.transform(xmlSource, outResult);
        } catch (Exception ex) {
            System.out.println(ex);
        }
    } // main(String[]) method
} // Transform class