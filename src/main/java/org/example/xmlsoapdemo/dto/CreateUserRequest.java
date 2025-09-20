package org.example.xmlsoapdemo.dto;


import javax.xml.bind.annotation.*;

// Create User Request
@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "CreateUserRequest")
@XmlType(name = "CreateUserRequest")
public class CreateUserRequest {

    private UserDto user;

    public CreateUserRequest() {
    }

    public CreateUserRequest(UserDto user) {
        this.user = user;
    }

    public UserDto getUser() {
        return user;
    }

    public void setUser(UserDto user) {
        this.user = user;
    }
}