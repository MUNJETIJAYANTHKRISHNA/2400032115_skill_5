package model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {
    
    @Value("101")
    private int id;
    
    @Value("Jayanth Krishna")
    private String name;
    
    @Value("Male")
    private String gender;

    // Field Autowiring
    @Autowired
    private Certification certification;

    public Student() {
    }

    public Student(int id, String name, String gender, Certification certification) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.certification = certification;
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

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Certification getCertification() {
        return certification;
    }

    public void setCertification(Certification certification) {
        this.certification = certification;
    }

    @Override
    public String toString() {
        return "Student [id=" + id + ", name=" + name + ", gender=" + gender + "]\n   +-> " + certification;
    }
}
