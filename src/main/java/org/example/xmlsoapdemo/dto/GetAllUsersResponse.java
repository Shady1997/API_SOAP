package org.example.xmlsoapdemo.dto;


import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import java.util.List;

// Get All Users Response
@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "GetAllUsersResponse")
@XmlType(name = "GetAllUsersResponse")
public class GetAllUsersResponse {

    private List<UserDto> users;
    private int count;
    private String status;

    public GetAllUsersResponse() {
    }

    public GetAllUsersResponse(List<UserDto> users) {
        this.users = users;
        this.count = users != null ? users.size() : 0;
        this.status = "success";
    }

    // Getters and Setters
    public List<UserDto> getUsers() {
        return users;
    }

    public void setUsers(List<UserDto> users) {
        this.users = users;
        this.count = users != null ? users.size() : 0;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}