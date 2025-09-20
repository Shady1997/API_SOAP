package org.example.xmlsoapdemo.config;

import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class StartupLogger {

    @EventListener(ApplicationReadyEvent.class)
    public void onApplicationReady() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("🚀 SOAP Web Service Started Successfully!");
        System.out.println("📄 WSDL: http://localhost:8686/soap/userservice?wsdl");
        System.out.println("🌐 Service: http://localhost:8686/soap/userservice");
        System.out.println("🗄️  H2 Console: http://localhost:8686/h2-console");
        System.out.println("=".repeat(60) + "\n");
    }
}
