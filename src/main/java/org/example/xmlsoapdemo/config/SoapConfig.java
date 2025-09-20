package org.example.xmlsoapdemo.config;

import org.example.xmlsoapdemo.service.impl.UserSoapServiceImpl;
import org.apache.cxf.Bus;
import org.apache.cxf.bus.spring.SpringBus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SoapConfig {

    @Bean(name = Bus.DEFAULT_BUS_ID)
    public SpringBus springBus() {
        return new SpringBus();
    }

    @Bean
    public EndpointImpl userSoapEndpoint(SpringBus springBus, UserSoapServiceImpl userSoapService) {
        EndpointImpl endpoint = new EndpointImpl(springBus, userSoapService);
        endpoint.publish("/userservice");
        System.out.println("SOAP Service published at /soap/userservice");
        return endpoint;
    }
}