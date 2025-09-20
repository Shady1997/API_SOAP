package org.example.xmlsoapdemo.dto;


import javax.xml.bind.annotation.*;

// Get User By ID Request
@XmlRootElement(name = "GetUserByIdRequest", namespace = "http://service.xmlsoapdemo.example.org/")
@XmlType(name = "GetUserByIdRequest", namespace = "http://service.xmlsoapdemo.example.org/")
@XmlAccessorType(XmlAccessType.PROPERTY)
public class GetUserByIdRequest {

    private Long userId;

    public GetUserByIdRequest() {
    }

    public GetUserByIdRequest(Long userId) {
        this.userId = userId;
    }

    @XmlElement(name = "userId", namespace = "http://service.xmlsoapdemo.example.org/")
    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        System.out.println("Setter called with: " + userId); // Debug log
        this.userId = userId;
    }
}
