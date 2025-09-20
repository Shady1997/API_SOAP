package org.example.xmlsoapdemo.dto;


import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

// Update User Request
@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "UpdateUserRequest")
@XmlType(name = "UpdateUserRequest")
public class UpdateUserRequest {
    private Long userId;
    private UserDto user;

    public UpdateUserRequest() {
    }

    public UpdateUserRequest(Long userId, UserDto user) {
        this.userId = userId;
        this.user = user;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public UserDto getUser() {
        return user;
    }

    public void setUser(UserDto user) {
        this.user = user;
    }
}