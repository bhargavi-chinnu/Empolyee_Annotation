package Bhargavi.EmployeeManagement;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {
        // Load configuration
        SessionFactory factory = new Configuration().configure("hibernate.cfg.xml")
                .addAnnotatedClass(Employee.class)
                .buildSessionFactory();

        Session session = factory.getCurrentSession();

        try {
            // Create employee object
            Employee emp = new Employee(11, "Bhargavi", "Chinnu");

            // Start transaction
            session.beginTransaction();

            // Save employee
            session.save(emp);

            // Commit transaction
            session.getTransaction().commit();

            System.out.println("Employee saved successfully!");
        } finally {
            factory.close();
        }
    }
}
