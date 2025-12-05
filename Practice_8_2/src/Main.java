//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    // Демонстрация методов StringBuilder
    StringBuilderDemo sbDemo = new StringBuilderDemo();
    System.out.println("=== ДЕМОНСТРАЦИЯ 12 МЕТОДОВ STRINGBUILDER ===");
    sbDemo.demonstrateStringBuilderMethods();

    // Демонстрация методов StringBuffer
    StringBufferDemo sbfDemo = new StringBufferDemo();
    System.out.println("\n=== ДЕМОНСТРАЦИЯ 12 МЕТОДОВ STRINGBUFFER ===");
    sbfDemo.demonstrateStringBufferMethods();

    // Демонстрация преобразований
    ConversionDemo conversionDemo = new ConversionDemo();
    System.out.println("\n=== ПРЕОБРАЗОВАНИЯ МЕЖДУ String, StringBuilder, StringBuffer ===");
    conversionDemo.demonstrateConversions();
}
