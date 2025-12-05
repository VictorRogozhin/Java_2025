import java.util.ArrayList;
import java.util.List;

public class WarningDemo {
    @SuppressWarnings({"unchecked", "rawtypes"})
    public void processData() {
        List list = new ArrayList(); // raw type
        list.add("test string");
        System.out.println("List processed: " + list.get(0));
    }
}