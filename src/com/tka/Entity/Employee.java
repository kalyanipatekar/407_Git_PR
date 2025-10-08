package com.tka.Entity;

import javax.annotation.processing.Generated;

@Entity
public class Employee {

    @Id
    @Generated(strategy = GenerationType.IDENTITY)
    private int eid;
    private String name;
    private int age;

    
    @JoinColumn(name = "aid") // This will create a foreign key column in Employee table
    private Address address;

    public Employee() {
        // Default constructor
    }

    public Employee(String name, int age, Address address) {
        this.name = name;
        this.age = age;
        this.address = address;
    }

    // Getters and Setters
    public int getEid() {
        return eid;
    }

    public void setEid(int eid) {
        this.eid = eid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Employee [eid=" + eid + ", name=" + name + ", age=" + age + ", address=" + address + "]";
    }
}
