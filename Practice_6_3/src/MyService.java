@ServiceAction(
        level = 3,
        name = "mainService",
        description = "Main business logic service"
)
public class MyService {
    public void execute() {
        Class<?> clazz = this.getClass();
        ServiceAction annotation = clazz.getAnnotation(ServiceAction.class);

        if (annotation != null) {
            System.out.println("=== Custom Annotation Demo ===");
            System.out.println("Service level: " + annotation.level());
            System.out.println("Service name: " + annotation.name());
            System.out.println("Description: " + annotation.description());
        }
    }
}