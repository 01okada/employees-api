package com.github._okada.employees.request;

public class EmployeeRequest {

    private String firstName;


    private String email;



    private String lastName;

    public EmployeeRequest(String firstName, String email, String latName) {
        this.firstName = firstName;
        this.email = email;
        this.lastName = latName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getLatName() {
        return lastName;
    }

    public void setLatName(String latName) {
        this.lastName = latName;
    }
}
