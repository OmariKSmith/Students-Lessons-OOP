package com.javaclass;

public class _04Encapsulation {
//                              A class is considered Encapsulated when:
//`                              1. The class serves 1 and only 1 purpose
//`                              2. Class members only serve the purpose of the class
//`                              3. Class members are protected using the appropriate access modifiers
//`                              4. Class members are accessed and mutated using getter and setter methods

                class App5 {
                    //variable are protected using the private access modifier
                    private int id;
                    private String password;
                    private String username;

                    public App5(int id, String password, String username) {
                        this.id = id;
                        this.password = password;
                        this.username = username;
                    }
                    //getters and setters provide the only access to variables
                    //after object is initialized through the constructor
                    public int getId() {
                        return id;
                    }

                    public void setId(int id) {
                        this.id = id;
                    }

                    public String getPassword() {
                        return password;
                    }

                    public void setPassword(String password) {
                        if (password == null || !isValidPassword(password)) {
                            throw new IllegalArgumentException("Password must be at least 8 characters long, include uppercase, lowercase, and a number.");
                        }
                        this.password = password;
                    }

                    public String getUsername() {
                        return username;
                    }

                    public void setUsername(String username) {
                        if (username == null || username.isBlank()) {
                            throw new IllegalArgumentException("Username cannot be empty");
                        }
                        this.username = username;
                    }

                    private boolean isValidPassword(String password) {
                        String pattern = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{8,}$";
                        return password.matches(pattern);
                    }
                }
}
