package org.example.xmlsoapdemo.dto;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

// Get User By ID Response
@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "GetUserByIdResponse", namespace = "http://service.xmlsoapdemo.example.org/")
@XmlType(name = "GetUserByIdResponse", namespace = "http://service.xmlsoapdemo.example.org/")
public class GetUserByIdResponse {
    private UserDto user;
    private String status;
    private String message;

    public GetUserByIdResponse() {
    }

    public GetUserByIdResponse(UserDto user) {
        this.user = user;
        this.status = "success";
        this.message = "User found successfully";
    }

    public static GetUserByIdResponse error(String message) {
        GetUserByIdResponse response = new GetUserByIdResponse();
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