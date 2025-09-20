package org.example.xmlsoapdemo.dto;


import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

// Delete User Request
@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "DeleteUserRequest")
@XmlType(name = "DeleteUserRequest")
public class DeleteUserRequest {
    private Long userId;
    private String username;
    private String password;

    public DeleteUserRequest() {
    }

    public DeleteUserRequest(Long userId, String username, String password) {
        this.userId = userId;
        this.username = username;
        this.password = password;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}