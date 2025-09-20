package org.example.xmlsoapdemo.dto;


import javax.xml.bind.annotation.*;

// Search Users Request
@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "SearchUsersRequest")
@XmlType(name = "SearchUsersRequest")
public class SearchUsersRequest {

    @XmlElement(required = true)
    private String name;

    public SearchUsersRequest() {
    }

    public SearchUsersRequest(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}