package model;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Certification {
    
    @Value("999")
    private int id;
    
    @Value("AWS Certified Solutions Architect")
    private String name;
    
    @Value("2026-06-15")
    private String dateOfCompletion;

    public Certification() {
    }

    public Certification(int id, String name, String dateOfCompletion) {
        this.id = id;
        this.name = name;
        this.dateOfCompletion = dateOfCompletion;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDateOfCompletion() {
        return dateOfCompletion;
    }

    public void setDateOfCompletion(String dateOfCompletion) {
        this.dateOfCompletion = dateOfCompletion;
    }

    @Override
    public String toString() {
        return "Certification [id=" + id + ", name=" + name + ", dateOfCompletion=" + dateOfCompletion + "]";
    }
}
