import java.util.ArrayList;
import java.util.List;

// Step 1: Observer Interface
interface Observer {
    void update(String notice);
}

// Step 2: Subject Interface
interface Subject {
    void addObserver(Observer observer);
    void removeObserver(Observer observer);
    void notifyObservers(String notice);
}

// Step 3: Concrete Subject Class
class RegistrarOffice implements Subject {
    private List<Observer> observers = new ArrayList<>();

    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String notice) {
        for (Observer observer : observers) {
            observer.update(notice);
        }
    }

    public void publishNotice(String notice) {
        System.out.println("\n[Registrar Office] Publishing notice: " + notice);
        notifyObservers(notice);
    }
}

// Step 4: Concrete Observer Classes
class Student implements Observer {
    private String name;
    private String email;

    public Student(String name, String email) {
        this.name = name;
        this.email = email;
    }

    @Override
    public void update(String notice) {
        System.out.println("Email to Student " + name + " (" + email + ") - Notice received: " + notice);
    }
}

class Employee implements Observer {
    private String name;
    private String email;

    public Employee(String name, String email) {
        this.name = name;
        this.email = email;
    }

    @Override
    public void update(String notice) {
        System.out.println("Email to Employee " + name + " (" + email + ") - Notice received: " + notice);
    }
}

// Step 5: Main Class
public class spring26 {
    public static void main(String[] args) {
        RegistrarOffice registrar = new RegistrarOffice();

        Observer student1 = new Student("Alice", "alice.student@example.com");
        Observer student2 = new Student("Rafiq", "rafiq.student@example.com");
        Observer employee1 = new Employee("Bob", "bob.employee@example.com");

        // Adding observers
        registrar.addObserver(student1);
        registrar.addObserver(student2);
        registrar.addObserver(employee1);

        // Sending notices
        registrar.publishNotice("Final Exam Schedule published.");
        registrar.publishNotice("University will remain closed for public holiday.");

        // Removing an observer
        registrar.removeObserver(student2);
        System.out.println("\n[Registrar Office] Removed Student Rafiq from the notice list.");

        // Sending another notice (only remaining observers receive it)
        registrar.publishNotice("Updated academic policy is now effective.");
    }
}
