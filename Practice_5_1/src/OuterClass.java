public class OuterClass {
    private String outerPrivate = "outer private";
    String outerPackage = "outer package";
    protected String outerProtected = "outer protected";
    public String outerPublic = "outer public";

    // Практика 1: Внутренние классы с разными спецификаторами доступа

    // Public внутренний класс
    public class PublicInner {
        public void accessOuter() {
            System.out.println("PublicInner: " + outerPrivate); // Доступ ко всем полям внешнего класса
        }
    }

    // Protected внутренний класс
    protected class ProtectedInner {
        protected void accessOuter() {
            System.out.println("ProtectedInner: " + outerProtected);
        }
    }

    // Package-private внутренний класс
    class PackageInner {
        void accessOuter() {
            System.out.println("PackageInner: " + outerPackage);
        }
    }

    // Private внутренний класс
    private class PrivateInner {
        private void accessOuter() {
            System.out.println("PrivateInner: " + outerPrivate);
        }
    }

    // Практика 3: Доступ внешнего класса к внутренним классам
    public void accessInnerClasses() {
        // Доступ к public внутреннему классу
        PublicInner publicInner = new PublicInner();
        publicInner.accessOuter();

        // Доступ к protected внутреннему классу
        ProtectedInner protectedInner = new ProtectedInner();
        protectedInner.accessOuter();

        // Доступ к package-private внутреннему классу
        PackageInner packageInner = new PackageInner();
        packageInner.accessOuter();

        // Доступ к private внутреннему классу
        PrivateInner privateInner = new PrivateInner();
        privateInner.accessOuter();
    }
}