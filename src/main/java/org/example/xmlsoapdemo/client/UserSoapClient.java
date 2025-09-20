package org.example.xmlsoapdemo.client;

import javax.xml.ws.Service;
import org.example.xmlsoapdemo.dto.*;
import org.example.xmlsoapdemo.service.UserSoapService;
import org.springframework.stereotype.Component;


import javax.xml.namespace.QName;
import java.net.URL;

@Component
public class UserSoapClient {

    private static final String SERVICE_URL = "http://localhost:8686/soap/userservice?wsdl";
    private static final String NAMESPACE_URI = "http://example.com/userservice";
    private static final String SERVICE_NAME = "UserSoapService";

    public UserSoapService getServicePort() throws Exception {
        URL wsdlURL = new URL(SERVICE_URL);
        QName serviceName = new QName(NAMESPACE_URI, SERVICE_NAME);
        Service service = Service.create(wsdlURL, serviceName);
        return service.getPort(UserSoapService.class);
    }

    // Example usage method
    public void testSoapService() {
        try {
            UserSoapService soapService = getServicePort();

            // Test getAllUsers
            GetAllUsersRequest getAllRequest = new GetAllUsersRequest();
            GetAllUsersResponse getAllResponse = soapService.getAllUsers(getAllRequest);
            System.out.println("Total users: " + getAllResponse.getCount());

            // Test getUserById
            GetUserByIdRequest getByIdRequest = new GetUserByIdRequest(1L);
            GetUserByIdResponse getByIdResponse = soapService.getUserById(getByIdRequest);
            if (getByIdResponse.getUser() != null) {
                System.out.println("Found user: " + getByIdResponse.getUser().getName());
            }

        } catch (Exception e) {
            System.err.println("Error testing SOAP service: " + e.getMessage());
        }
    }
}
