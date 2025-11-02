package org.SOLID_Principles.SRP;

public class User {
    private String name;
    private double contactNo;
    private String email;

    public User(String name, double contactNo, String email){
        this.name=name;
        this.contactNo=contactNo;
        this.email=email;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }

}
