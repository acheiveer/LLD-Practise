package org.SOLID_Principles.SRP;

public class UserRepository {
    public void saveUser(User user){
        System.out.println("User " + user.getName() + " Saved to DB");
    }
}
