package com.springboot.firstjobapp.job;

import com.springboot.firstjobapp.company.Company;
import jakarta.persistence.*;

import java.util.PrimitiveIterator;

@Entity
//@Table(name="job_table")
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String description;
    private String minSalary;
    private String maxSalary;
    private String location;

    @ManyToOne
    private Company company;

    //this is needed by JPA entity to create an instances of the class. we can also no.of other constructor
    public Job() {
    }

    public Job(Long id, String title, String description, String minSalary, String maxSalary, String location, Company company) {
        this.id = id;
        this.title = title;

        this.minSalary = minSalary;
        this.maxSalary = maxSalary;
        this.location = location;
        this.description = description;
        this.company=company;
        //Object will be printed in the sequence of the parameters sent to the constructor.
        //Constructorr plays a key role for in Spring.
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getMinSalary() {
        return minSalary;
    }

    public void setMinSalary(String minSalary) {
        this.minSalary = minSalary;
    }

    public String getMaxSalary() {
        return maxSalary;
    }

    public void setMaxSalary(String maxSalary) {
        this.maxSalary = maxSalary;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }
}
