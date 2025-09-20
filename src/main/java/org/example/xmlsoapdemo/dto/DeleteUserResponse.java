package org.example.xmlsoapdemo.dto;


import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

// Delete User Response
@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "DeleteUserResponse")
@XmlType(name = "DeleteUserResponse")
public class DeleteUserResponse {
    private String status;
    private String message;

    public DeleteUserResponse() {
    }

    public DeleteUserResponse(String message) {
        this.status = "success";
        this.message = message;
    }

    public static DeleteUserResponse error(String message) {
        DeleteUserResponse response = new DeleteUserResponse();
        response.status = "error";
        response.message = message;
        return response;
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