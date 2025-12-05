class ExampleClass {
    int a;
    int b;
    int c;
    int z;

    public ExampleClass() {
        this(0, 0, 0);
    }

    public ExampleClass(int a) {
        this(a, 0, 0);
    }

    public ExampleClass(int a, int b) {
        this(a, b, 0);
    }

    public ExampleClass(int a, int b, int c) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.z = 1;
    }
}