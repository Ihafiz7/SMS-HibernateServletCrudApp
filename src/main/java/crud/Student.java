package crud;

import jakarta.persistence.*;

@Entity
@Table(name = "Students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    
    @Column(name = "name",nullable = false,length = 100)
    private String name;
    
    @Column(name = "subject", nullable = false,length = 30)
    private String subject;
    
    @Column(name = "department",nullable = false,length = 30)
    private String dept;

    public Student(String name, String subject, String dept) {
        this.name = name;
        this.subject = subject;
        this.dept = dept;
    }

    public Student() {}

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }
    
    
    
    
    
}
