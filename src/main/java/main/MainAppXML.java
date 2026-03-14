package main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import model.Student;

public class MainAppXML {
    public static void main(String[] args) {
        // Load Spring Container utilizing XML Configuration for component scanning
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        
        System.out.println("====== SPRING AUTOWIRING DEMO (XML component-scan) ======\n");

        // Retrieve the Student bean from the application context
        Student student = context.getBean(Student.class);
        
        System.out.println("Student Details (Including Injected Certification):");
        System.out.println("--------------------------------------------------");
        System.out.println("ID: " + student.getId());
        System.out.println("Name: " + student.getName());
        System.out.println("Gender: " + student.getGender());
        System.out.println("Certification: " + student.getCertification().getName() + " (Date: " + student.getCertification().getDateOfCompletion() + ")");
        System.out.println("\nSuccessfully demonstrated Component Scanning via XML!");
    }
}
