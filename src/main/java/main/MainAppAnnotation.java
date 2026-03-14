package main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import config.AppConfig;
import model.Student;

public class MainAppAnnotation {
    public static void main(String[] args) {
        // Load Spring Container utilizing Annotation Configuration
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        
        System.out.println("====== SPRING AUTOWIRING DEMO (@Configuration) ======\n");

        // Retrieve the Student bean from the application context
        Student student = context.getBean(Student.class);
        
        System.out.println("Student Details (Including Injected Certification):");
        System.out.println("--------------------------------------------------");
        System.out.println("ID: " + student.getId());
        System.out.println("Name: " + student.getName());
        System.out.println("Gender: " + student.getGender());
        System.out.println("Certification: " + student.getCertification().getName() + " (Date: " + student.getCertification().getDateOfCompletion() + ")");
        System.out.println("\nSuccessfully demonstrated @Autowired field injection!");
    }
}
