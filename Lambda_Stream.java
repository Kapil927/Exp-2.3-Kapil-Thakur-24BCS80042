import java.util.*;
import java.util.stream.*;
import java.util.Comparator;
import java.util.Optional;

// Employee Class
class Employee {
    private String name;
    private int age;
    private double salary;

    public Employee(String name, int age, double salary) {
        this.name = name; this.age = age; this.salary = salary;
    }
    public String getName() { return name; }
    public int getAge() { return age; }
    public double getSalary() { return salary; }

    @Override
    public String toString() {
        return name + " | Age: " + age + " | Salary: " + salary;
    }
}

// Student Class
class Student {
    private String name;
    private double marks;

    public Student(String name, double marks) {
        this.name = name; this.marks = marks;
    }
    public String getName() { return name; }
    public double getMarks() { return marks; }
}

// Product Class
class Product {
    private String name;
    private double price;
    private String category;

    public Product(String name, double price, String category) {
        this.name = name; this.price = price; this.category = category;
    }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getCategory() { return category; }

    @Override
    public String toString() {
        return name + " | " + category + " | $" + price;
    }
}

public class MenuProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Sample Data
        List<Employee> employees = new ArrayList<>(Arrays.asList(
            new Employee("Kapil", 25, 50000),
            new Employee("Anita", 30, 70000),
            new Employee("Ravi", 22, 40000),
            new Employee("Deepa", 28, 60000)
        ));

        List<Student> students = Arrays.asList(
            new Student("Kapil", 82),
            new Student("Anita", 65),
            new Student("Ravi", 90),
            new Student("Deepa", 74),
            new Student("Sunita", 88)
        );

        List<Product> products = Arrays.asList(
            new Product("Laptop", 75000, "Electronics"),
            new Product("Phone", 50000, "Electronics"),
            new Product("Shoes", 3000, "Fashion"),
            new Product("Shirt", 1500, "Fashion"),
            new Product("Fridge", 40000, "Appliances"),
            new Product("Microwave", 12000, "Appliances")
        );

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Sort Employees (Lambda Expressions)");
            System.out.println("2. Filter & Sort Students (Streams)");
            System.out.println("3. Product Operations (Streams)");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\n--- Employee Sorting ---");
                    System.out.println("a) Sort by Name");
                    System.out.println("b) Sort by Age");
                    System.out.println("c) Sort by Salary (Descending)");
                    System.out.print("Enter choice: ");
                    char empChoice = sc.next().charAt(0);

                    if (empChoice == 'a') {
                        employees.sort((e1, e2) -> e1.getName().compareTo(e2.getName()));
                    } else if (empChoice == 'b') {
                        employees.sort((e1, e2) -> Integer.compare(e1.getAge(), e2.getAge()));
                    } else if (empChoice == 'c') {
                        employees.sort((e1, e2) -> Double.compare(e2.getSalary(), e1.getSalary()));
                    }
                    employees.forEach(System.out::println);
                    break;

                case 2:
                    System.out.println("\n--- Students Scoring Above 75% ---");
                    students.stream()
                            .filter(s -> s.getMarks() > 75)
                            .sorted((s1, s2) -> Double.compare(s2.getMarks(), s1.getMarks()))
                            .map(Student::getName)
                            .forEach(System.out::println);
                    break;

                case 3:
                    System.out.println("\n--- Product Stream Operations ---");

                    System.out.println("\nProducts Grouped by Category:");
                    Map<String, List<Product>> grouped = products.stream()
                            .collect(Collectors.groupingBy(Product::getCategory));
                    grouped.forEach((category, list) -> 
                        System.out.println(category + " -> " + list));

                    System.out.println("\nMost Expensive Product in Each Category:");
                    Map<String, Optional<Product>> maxProduct = products.stream()
                            .collect(Collectors.groupingBy(
                                    Product::getCategory,
                                    Collectors.maxBy(Comparator.comparing(Product::getPrice))
                            ));
                    maxProduct.forEach((cat, prod) -> 
                        System.out.println(cat + " -> " + prod.orElse(null)));

                    double avgPrice = products.stream()
                            .collect(Collectors.averagingDouble(Product::getPrice));
                    System.out.println("\nAverage Price of All Products: " + avgPrice);
                    break;

                case 4:
                    System.out.println("Exiting... Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
