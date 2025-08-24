package com.tap.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

@Entity // Marks this class as a Hibernate entity (mapped to a table)
@Table(name = "employee") // Optional: Maps this entity to "employee" table in DB
public class Employee {

    @Id // Marks this field as the primary key
    private int id;

    @Column(name = "name") // Optional: Maps this field to "name" column
    private String name;

    @Column(name = "email") // Optional: Maps this field to "email" column
    private String email;

    @Column(name = "role") // Optional: Maps this field to "role" column
    private String role;

    @Column(name = "salary") // Optional: Maps this field to "salary" column
    private double salary;

    // Default constructor (required by Hibernate)
    public Employee() {}

    // Parameterized constructor for convenience
    public Employee(int id, String name, String email, String role, double salary) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.role = role;
        this.salary = salary;
    }

    // Getter and Setter methods for each field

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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

 // toString() method to print Employee object in readable format
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", email=" + email + ", role=" + role + ", salary=" + salary
				+ "]";
	}

    
    
}
