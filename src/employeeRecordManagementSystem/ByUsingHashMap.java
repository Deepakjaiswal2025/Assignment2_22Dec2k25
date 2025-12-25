package employeeRecordManagementSystem;
import java.util.HashMap;

class Employee {
    int id;
    String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public String toString() {
        return id + " - " + name;
    }
}

public class ByUsingHashMap  {
    public static void main(String[] args) {

        HashMap<Integer, Employee> map = new HashMap<>();

        map.put(1, new Employee(1, "Deepak"));
        map.put(2, new Employee(2, "Amit"));

        // HashMap allows ONE null key & multiple null values
        map.put(null, new Employee(3, "Rahul"));
        map.put(4, null);

        System.out.println("HashMap Data:");
        System.out.println(map);
    }
}

