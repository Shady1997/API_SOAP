package org.example.xmlsoapdemo.dto;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

// Update User Response
@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "UpdateUserResponse")
@XmlType(name = "UpdateUserResponse")
public class UpdateUserResponse {
    private UserDto user;
    private String status;
    private String message;

    public UpdateUserResponse() {
    }

    public UpdateUserResponse(UserDto user) {
        this.user = user;
        this.status = "success";
        this.message = "User updated successfully";
    }

    public static UpdateUserResponse error(String message) {
        UpdateUserResponse response = new UpdateUserResponse();
        response.status = "error";
        response.message = message;
        return response;
    }

    // Getters and Setters
    public UserDto getUser() {
        return user;
    }

    public void setUser(UserDto user) {
        this.user = user;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}