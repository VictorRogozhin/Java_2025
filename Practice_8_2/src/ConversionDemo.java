public class ConversionDemo {

    public void demonstrateConversions() {
        System.out.println("=== ПРЕОБРАЗОВАНИЯ МЕЖДУ String, StringBuilder, StringBuffer ===");

        // String -> StringBuilder
        String str = "Hello World";
        StringBuilder sbFromString = new StringBuilder(str);
        System.out.println("String -> StringBuilder: " + sbFromString);

        // String -> StringBuffer
        StringBuffer sbfFromString = new StringBuffer(str);
        System.out.println("String -> StringBuffer: " + sbfFromString);

        // StringBuilder -> String
        StringBuilder sb = new StringBuilder("Java");
        String stringFromSB = sb.toString();
        System.out.println("StringBuilder -> String: " + stringFromSB);

        // StringBuffer -> String
        StringBuffer sbf = new StringBuffer("Programming");
        String stringFromSBF = sbf.toString();
        System.out.println("StringBuffer -> String: " + stringFromSBF);

        // StringBuilder -> StringBuffer через String
        StringBuilder sb2 = new StringBuilder("Conversion");
        String temp = sb2.toString();
        StringBuffer sbf2 = new StringBuffer(temp);
        System.out.println("StringBuilder -> String -> StringBuffer: " + sbf2);

        // StringBuffer -> StringBuilder через String
        StringBuffer sbf3 = new StringBuffer("Example");
        String temp2 = sbf3.toString();
        StringBuilder sb3 = new StringBuilder(temp2);
        System.out.println("StringBuffer -> String -> StringBuilder: " + sb3);
    }
}