package com.github._okada.employees.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class EmployeeRequest {


    @NotBlank(message="First name is mandatory")
    @Size(min=2, max=50)
    private String firstName;

    @NotBlank(message="Last name is mandatory")
    @Size(min=2, max=50)
    private String email;

    @NotBlank(message="email is mandatory")
    @Email(message ="please provide a valid email")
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
