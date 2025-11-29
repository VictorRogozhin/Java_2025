public class OldClass {
    @Deprecated
    public void oldMethod() {
        System.out.println("This method is deprecated!");
    }

    @Deprecated(since = "2.0", forRemoval = true)
    public void veryOldMethod() {
        System.out.println("This will be removed soon!");
    }
}