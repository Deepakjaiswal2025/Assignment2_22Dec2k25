package employeeRecordManagementSystem;
import java.util.Hashtable;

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

public class ByusingHashSet {
    public static void main(String[] args) {

        Hashtable<Integer, Employee> table = new Hashtable<>();

        table.put(1, new Employee(1, "Deepak"));
        table.put(2, new Employee(2, "Amit"));

        // Hashtable does NOT allow null key or value
        try {
            table.put(null, new Employee(3, "Rahul"));
        } catch (Exception e) {
            System.out.println("Hashtable does not allow null key/value");
        }

        System.out.println("Hashtable Data:");
        System.out.println(table);
    }
}


