package employeeRecordManagementSystem;
import java.util.TreeMap;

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

public class ByUsingTreeMap {
    public static void main(String[] args) {

        TreeMap<Integer, Employee> treeMap = new TreeMap<>();

        treeMap.put(3, new Employee(3, "Rahul"));
        treeMap.put(1, new Employee(1, "Deepak"));
        treeMap.put(2, new Employee(2, "Amit"));

        // TreeMap does NOT allow null key
        try {
            treeMap.put(null, new Employee(4, "Suresh"));
        } catch (Exception e) {
            System.out.println("TreeMap does not allow null key");
        }

        System.out.println("TreeMap Data (Sorted):");
        System.out.println(treeMap);
    }
}


