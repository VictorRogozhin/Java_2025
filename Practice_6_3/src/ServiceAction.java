import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target(ElementType.TYPE)
public @interface ServiceAction {
    int level();
    String name() default "defaultService";
    String description();
}