package org.lld.creational.builder;

public class User {
    private final String firstName;
    private final String lastName;
    private final int age;
    private final String phone;
    private final String address;

    private User(UserBuilder userBuilder){
        this.firstName=userBuilder.firstName;
        this.lastName=userBuilder.lastName;
        this.age= userBuilder.age;
        this.phone=userBuilder.phone;
        this.address=userBuilder.address;
    }

    public String getFirstName(){
        return this.firstName;
    }
    public String getLastName(){
        return this.lastName;
    }
    public int getAge(){
        return  this.age;
    }
    public String getPhone(){
        return this.phone;
    }
    public String getAddress(){
        return this.address;
    }

    public static UserBuilder builder(String firstName,String lastName){
        return new UserBuilder(firstName,lastName);
    }

    @Override
    public String toString() {
        return "User: " + firstName + " " + lastName + ", Age: " + age + ", Phone: " + phone + ", Address: " + address;
    }

    public static class UserBuilder{
        private final String firstName;
        private final String lastName;
        private int age;
        private String phone;
        private String address;

        public UserBuilder(String firstName,String lastName){
            this.firstName=firstName;
            this.lastName=lastName;
        }
        public UserBuilder age(int age){
            this.age=age;
            return this;
        }
        public UserBuilder phone(String phone){
            this.phone=phone;
            return this;
        }
        public UserBuilder address(String address){
            this.address=address;
            return this;
        }

        public User build(){
            return new User(this);
        }
    }
}
