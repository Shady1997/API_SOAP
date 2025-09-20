package org.example.xmlsoapdemo.dto;


import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

// Get Active Users Request
@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "GetActiveUsersRequest")
@XmlType(name = "GetActiveUsersRequest")
public class GetActiveUsersRequest {
    // Empty request body for getting active users
}

