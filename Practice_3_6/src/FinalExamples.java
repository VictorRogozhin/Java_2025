public class FinalExamples {
    // final параметр метода
    public void processFinalParam(final int param) {
        // final локальная переменная
        final int localVar;
        localVar = 100;

        // final локальная переменная с немедленной инициализацией
        final int anotherLocal = 200;
    }

    public final void finalMethod() {
        System.out.println("Это final метод");
    }
}