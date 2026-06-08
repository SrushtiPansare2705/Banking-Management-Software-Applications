package com.bankingsystem.entity;

import jakarta.persistence.*;

@Entity
@Table(name="customer_record")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="Name")
    private String name;

    @Column(name="Address")
    private String address;

    @Column(name="Age")
    private int age;

    @ManyToOne
    @JoinColumn(name="Bank_id")
    private Bank bank;

    public Customer() {

    }

    public Customer(String name, String address, int age, Bank bank) {
        this.name = name;
        this.address = address;
        this.age = age;
        this.bank = bank;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Bank getBank() {
        return bank;
    }

    public void setBank(Bank bank) {
        this.bank = bank;
    }
}