package com.example.simulatingoperationsofenclavemanagement;

import java.time.LocalDate;

public class User {
    private string id,name,phoneNO,email,address,gender,password;
    private LocalDate dob,doj;

    public User(string id, string name, string phoneNO, string email, string address, string gender, string password, LocalDate dob, LocalDate doj) {
        this.id = id;
        this.name = name;
        this.phoneNO = phoneNO;
        this.email = email;
        this.address = address;
        this.gender = gender;
        this.password = password;
        this.dob = dob;
        this.doj = doj;
    }

    public string getId() {
        return id;
    }

    public void setId(string id) {
        this.id = id;
    }

    public string getName() {
        return name;
    }

    public void setName(string name) {
        this.name = name;
    }

    public string getPhoneNO() {
        return phoneNO;
    }

    public void setPhoneNO(string phoneNO) {
        this.phoneNO = phoneNO;
    }

    public string getEmail() {
        return email;
    }

    public void setEmail(string email) {
        this.email = email;
    }

    public string getAddress() {
        return address;
    }

    public void setAddress(string address) {
        this.address = address;
    }

    public string getGender() {
        return gender;
    }

    public void setGender(string gender) {
        this.gender = gender;
    }

    public string getPassword() {
        return password;
    }

    public void setPassword(string password) {
        this.password = password;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public LocalDate getDoj() {
        return doj;
    }

    public void setDoj(LocalDate doj) {
        this.doj = doj;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name=" + name +
                ", phoneNO=" + phoneNO +
                ", email=" + email +
                ", address=" + address +
                ", gender=" + gender +
                ", password=" + password +
                ", dob=" + dob +
                ", doj=" + doj +
                '}';
    }
}

