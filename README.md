# SOAP Web Service - User Management API

A comprehensive Spring Boot SOAP web service for user management operations with complete CRUD functionality, authentication, and H2 database integration.

## Table of Contents

- [Project Overview](#project-overview)
- [Technology Stack](#technology-stack)
- [Prerequisites](#prerequisites)
- [Installation & Setup](#installation--setup)
- [Running the Application](#running-the-application)
- [API Endpoints](#api-endpoints)
- [Authentication](#authentication)
- [Testing with Postman](#testing-with-postman)
- [Testing with RestAssured](#testing-with-restassured)
- [Sample Test Cases](#sample-test-cases)
- [Database Access](#database-access)
- [Troubleshooting](#troubleshooting)

## Project Overview

This SOAP web service provides complete user management functionality including:
- Create, Read, Update, Delete (CRUD) operations
- User search by name
- Active user filtering
- Authentication for delete operations
- Automatic sample data initialization
- WSDL generation for client integration

## Technology Stack

- **Framework**: Spring Boot 2.7.17
- **SOAP Implementation**: Apache CXF 3.5.5
- **Database**: H2 (In-memory)
- **ORM**: Spring Data JPA
- **Build Tool**: Maven
- **Java Version**: 17
- **XML Binding**: JAXB
- **Validation**: Bean Validation (JSR-303)

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- IDE (IntelliJ IDEA, Eclipse, VS Code)
- Postman (for testing)
- SoapUI (optional, for advanced SOAP testing)

## Installation & Setup

### 1. Clone the Repository
```bash
git clone <repository-url>
cd xml-soap-demo
```

### 2. Verify Java and Maven Installation
```bash
java -version
mvn -version
```

### 3. Install Dependencies
```bash
mvn clean install
```

## Running the Application

### 1. Start the Application
```bash
mvn spring-boot:run
```

Or run the main class directly:
```bash
java -jar target/xml-soap-demo-1.0.0.jar
```

### 2. Verify Application Startup
The application will start on port **8686**. Look for this console output:
```
SOAP Service published at /soap/userservice
WSDL available at: http://localhost:8686/soap/userservice?wsdl
H2 Console: http://localhost:8686/h2-console
Sample data initialized!
```

### 3. Access Points
- **SOAP Service**: `http://localhost:8686/soap/userservice`
- **WSDL**: `http://localhost:8686/soap/userservice?wsdl`
- **H2 Console**: `http://localhost:8686/h2-console`

## API Endpoints

### Available SOAP Operations

| Operation | Description | Authentication Required |
|-----------|-------------|------------------------|
| `getAllUsers` | Retrieve all users | No |
| `getUserById` | Get user by ID | No |
| `createUser` | Create new user | No |
| `updateUser` | Update existing user | No |
| `deleteUser` | Delete user | Yes (admin/admin123) |

### Sample Data

The application initializes with 5 sample users:
- John Doe (john.doe@example.com)
- Jane Smith (jane.smith@example.com)
- Bob Johnson (bob.johnson@example.com)
- Alice Brown (alice.brown@example.com)
- Charlie Wilson (charlie.wilson@example.com) - *Inactive*

## Authentication

Only the **DELETE** operation requires authentication:
- **Username**: `admin`
- **Password**: `admin123`

## Testing with Postman

### Setup Postman for SOAP

1. **Create New Request**
    - Method: `POST`
    - URL: `http://localhost:8686/soap/userservice`

2. **Set Headers**
   ```
   Content-Type: text/xml; charset=utf-8
   SOAPAction: ""
   ```

### Test Cases

#### 1. Get All Users
**Request Body:**
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:ser="http://service.xmlsoapdemo.example.org/">
   <soapenv:Header/>
   <soapenv:Body>
      <ser:getAllUsers/>
   </soapenv:Body>
</soapenv:Envelope>
```

**Expected Response:** List of all users with count and status

#### 2. Get User by ID
**Request Body:**
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:ser="http://service.xmlsoapdemo.example.org/">
    <soapenv:Header/>
    <soapenv:Body>
        <ser:getUserById>
            <request xmlns="">
                <ser:userId>1</ser:userId>
            </request>
        </ser:getUserById>
    </soapenv:Body>
</soapenv:Envelope>

```

**Expected Response:** User details with success status

#### 3. Create User
**Request Body:**
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:ser="http://service.xmlsoapdemo.example.org/">
    <soapenv:Header/>
    <soapenv:Body>
        <ser:createUser>
            <request xmlns="">
                <user xmlns="">
                    <address>123 Main St</address>
                    <phone>+1234567890</phone>
                    <name>John Doe</name>
                    <active>true</active>
                    <email>john001.doe@example.com</email>
                </user>
            </request>
        </ser:createUser>
    </soapenv:Body>
</soapenv:Envelope>
```

**Expected Response:** Created user with assigned ID

#### 4. Update User
**Request Body:**
```xml
<?xml version="1.0" encoding="UTF-8"?>
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:ser="http://service.xmlsoapdemo.example.org/">
    <soapenv:Header/>
    <soapenv:Body>
        <ser:updateUser>
            <request xmlns="">
                <userId>1</userId>
                <user xmlns="">
                    <address>456 Updated Street</address>
                    <phone>+9876543210</phone>
                    <name>John Doe Updated</name>
                    <active>true</active>
                    <email>john.doe.updated@example.com</email>
                </user>
            </request>
        </ser:updateUser>
    </soapenv:Body>
</soapenv:Envelope>
```

**Expected Response:** Updated user details
```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
    <soap:Body>
        <ns2:updateUserResponse xmlns:ns2="http://service.xmlsoapdemo.example.org/">
            <return>
                <user>
                    <id>1</id>
                    <name>John Doe Updated</name>
                    <email>john.doe.updated@example.com</email>
                    <phone>+9876543210</phone>
                    <address>456 Updated Street</address>
                    <active>true</active>
                </user>
                <status>success</status>
                <message>User updated successfully</message>
            </return>
        </ns2:updateUserResponse>
    </soap:Body>
</soap:Envelope>
```
#### 5. Delete User (with Authentication)
**Request Body:**
```xml
<?xml version="1.0" encoding="UTF-8"?>
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:ser="http://service.xmlsoapdemo.example.org/">
    <soapenv:Header/>
    <soapenv:Body>
        <ser:deleteUser>
            <request xmlns="">
                <userId>1</userId>
                <username>admin</username>
                <password>admin123</password>
            </request>
        </ser:deleteUser>
    </soapenv:Body>
</soapenv:Envelope>
```

**Expected Response:** Success confirmation message
```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
<soap:Body>
<ns2:deleteUserResponse xmlns:ns2="http://service.xmlsoapdemo.example.org/">
<return>
<status>success</status>
<message>User with ID 1 has been deleted successfully</message>
</return>
</ns2:deleteUserResponse>
</soap:Body>
</soap:Envelope>
```
#### 6. Get Active Users
**Request Body:**
```xml
<?xml version="1.0" encoding="UTF-8"?>
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:ser="http://service.xmlsoapdemo.example.org/">
  <soapenv:Header/>
  <soapenv:Body>
    <ser:getActiveUsers>
      <arg0 xmlns=""/>
    </ser:getActiveUsers>
  </soapenv:Body>
</soapenv:Envelope>
```
**Expected Response:** List of all active users with count and status
```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
    <soap:Body>
        <ns2:getActiveUsersResponse xmlns:ns2="http://service.xmlsoapdemo.example.org/">
            <return>
                <users>
                    <id>2</id>
                    <name>Jane Smith</name>
                    <email>jane.smith@example.com</email>
                    <phone>+1234567891</phone>
                    <address>456 Oak Ave, City, Country</address>
                    <active>true</active>
                </users>
                <users>
                    <id>3</id>
                    <name>Bob Johnson</name>
                    <email>bob.johnson@example.com</email>
                    <phone>+1234567892</phone>
                    <address>789 Pine Rd, City, Country</address>
                    <active>true</active>
                </users>
                <users>
                    <id>4</id>
                    <name>Alice Brown</name>
                    <email>alice.brown@example.com</email>
                    <phone>+1234567893</phone>
                    <address>321 Elm St, City, Country</address>
                    <active>true</active>
                </users>
                <users>
                    <id>6</id>
                    <name>John Doe</name>
                    <email>john001.doe@example.com</email>
                    <phone>+1234567890</phone>
                    <address>123 Main St</address>
                    <active>true</active>
                </users>
                <count>4</count>
                <status>success</status>
            </return>
        </ns2:getActiveUsersResponse>
    </soap:Body>
</soap:Envelope>
```

#### 7. Search Users by Name
**Request Body:**
```xml
<?xml version="1.0" encoding="UTF-8"?>
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:ser="http://service.xmlsoapdemo.example.org/">
  <soapenv:Header/>
  <soapenv:Body>
    <ser:searchUsers>
      <arg0 xmlns="">
        <name>John</name>
      </arg0>
    </ser:searchUsers>
  </soapenv:Body>
</soapenv:Envelope>
```

**Expected Response:** Return user which match the name
```xml
<soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
    <soap:Body>
        <ns2:searchUsersResponse xmlns:ns2="http://service.xmlsoapdemo.example.org/">
            <return>
                <users>
                    <id>3</id>
                    <name>Bob Johnson</name>
                    <email>bob.johnson@example.com</email>
                    <phone>+1234567892</phone>
                    <address>789 Pine Rd, City, Country</address>
                    <active>true</active>
                </users>
                <users>
                    <id>6</id>
                    <name>John Doe</name>
                    <email>john001.doe@example.com</email>
                    <phone>+1234567890</phone>
                    <address>123 Main St</address>
                    <active>true</active>
                </users>
                <count>2</count>
                <status>success</status>
            </return>
        </ns2:searchUsersResponse>
    </soap:Body>
</soap:Envelope>
```

### Postman Collection Export

Create a Postman Collection with these test cases:

```json
{
  "info": {
    "name": "SOAP User Service",
    "schema": "https://schema.getpostman.com/json/collection/v2.1.0/collection.json"
  },
  "item": [
    {
      "name": "Get All Users",
      "request": {
        "method": "POST",
        "header": [
          {
            "key": "Content-Type",
            "value": "text/xml; charset=utf-8"
          },
          {
            "key": "SOAPAction",
            "value": ""
          }
        ],
        "body": {
          "mode": "raw",
          "raw": "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\"><soapenv:Header/><soapenv:Body><GetAllUsersRequest/></soapenv:Body></soapenv:Envelope>"
        },
        "url": {
          "raw": "http://localhost:8686/soap/userservice",
          "host": ["localhost"],
          "port": "8686",
          "path": ["soap", "userservice"]
        }
      }
    }
  ]
}
```

## Testing with RestAssured

### Maven Dependency
Add to your test dependencies:
```xml
<dependency>
    <groupId>io.rest-assured</groupId>
    <artifactId>rest-assured</artifactId>
    <version>5.3.0</version>
    <scope>test</scope>
</dependency>
```

### Sample RestAssured Test Class

```java
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
public class UserSoapServiceTest {

    @BeforeAll
    public static void setup() {
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = 8686;
        RestAssured.basePath = "/soap/userservice";
    }

    @Test
    public void testGetAllUsers() {
        String soapRequest = """
            <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/">
               <soapenv:Header/>
               <soapenv:Body>
                  <GetAllUsersRequest/>
               </soapenv:Body>
            </soapenv:Envelope>
            """;

        given()
            .contentType("text/xml; charset=utf-8")
            .header("SOAPAction", "")
            .body(soapRequest)
        .when()
            .post()
        .then()
            .statusCode(200)
            .body(containsString("GetAllUsersResponse"))
            .body(containsString("status>success"));
    }

    @Test
    public void testGetUserById() {
        String soapRequest = """
            <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/">
               <soapenv:Header/>
               <soapenv:Body>
                  <GetUserByIdRequest>
                     <userId>1</userId>
                  </GetUserByIdRequest>
               </soapenv:Body>
            </soapenv:Envelope>
            """;

        given()
            .contentType("text/xml; charset=utf-8")
            .header("SOAPAction", "")
            .body(soapRequest)
        .when()
            .post()
        .then()
            .statusCode(200)
            .body(containsString("GetUserByIdResponse"))
            .body(containsString("John Doe"));
    }

    @Test
    public void testCreateUser() {
        String soapRequest = """
            <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/">
               <soapenv:Header/>
               <soapenv:Body>
                  <CreateUserRequest>
                     <user>
                        <name>Test User RestAssured</name>
                        <email>restassured@example.com</email>
                        <phone>+1111111111</phone>
                        <address>RestAssured Street</address>
                        <active>true</active>
                     </user>
                  </CreateUserRequest>
               </soapenv:Body>
            </soapenv:Envelope>
            """;

        given()
            .contentType("text/xml; charset=utf-8")
            .header("SOAPAction", "")
            .body(soapRequest)
        .when()
            .post()
        .then()
            .statusCode(200)
            .body(containsString("CreateUserResponse"))
            .body(containsString("Test User RestAssured"));
    }

    @Test
    public void testDeleteUserWithAuth() {
        String soapRequest = """
            <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/">
               <soapenv:Header/>
               <soapenv:Body>
                  <DeleteUserRequest>
                     <userId>2</userId>
                     <username>admin</username>
                     <password>admin123</password>
                  </DeleteUserRequest>
               </soapenv:Body>
            </soapenv:Envelope>
            """;

        given()
            .contentType("text/xml; charset=utf-8")
            .header("SOAPAction", "")
            .body(soapRequest)
        .when()
            .post()
        .then()
            .statusCode(200)
            .body(containsString("DeleteUserResponse"))
            .body(containsString("deleted successfully"));
    }

    @Test
    public void testDeleteUserUnauthorized() {
        String soapRequest = """
            <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/">
               <soapenv:Header/>
               <soapenv:Body>
                  <DeleteUserRequest>
                     <userId>3</userId>
                     <username>wrong</username>
                     <password>wrong</password>
                  </DeleteUserRequest>
               </soapenv:Body>
            </soapenv:Envelope>
            """;

        given()
            .contentType("text/xml; charset=utf-8")
            .header("SOAPAction", "")
            .body(soapRequest)
        .when()
            .post()
        .then()
            .statusCode(200)
            .body(containsString("Unauthorized"));
    }
}
```

## Sample Test Cases

### Positive Test Cases

1. **Create User with Valid Data**
    - Input: Complete user information
    - Expected: User created successfully with assigned ID

2. **Retrieve Existing User**
    - Input: Valid user ID
    - Expected: User details returned

3. **Update User Information**
    - Input: Valid user ID and updated data
    - Expected: User updated successfully

4. **Delete User with Valid Authentication**
    - Input: Valid user ID with admin credentials
    - Expected: User deleted successfully

### Negative Test Cases

1. **Get Non-existent User**
    - Input: Invalid user ID (999)
    - Expected: "User not found" error

2. **Create User with Duplicate Email**
    - Input: Email that already exists
    - Expected: "User with email already exists" error

3. **Delete User without Authentication**
    - Input: User ID without credentials
    - Expected: "Unauthorized" error

4. **Create User with Invalid Email**
    - Input: Malformed email address
    - Expected: Validation error

### Edge Cases

1. **Create User with Minimal Data**
    - Input: Only name and email
    - Expected: User created with default values

2. **Update User with Partial Data**
    - Input: Only some fields to update
    - Expected: Only specified fields updated

3. **Get All Users When None Exist**
    - Input: Empty database
    - Expected: Empty list with count = 0

## Database Access

### H2 Console Access
1. Open: `http://localhost:8686/h2-console`
2. Connection Details:
    - **JDBC URL**: `jdbc:h2:mem:testdb`
    - **Username**: `sa`
    - **Password**: `password`
    - **Driver Class**: `org.h2.Driver`

### Useful SQL Queries
```sql
-- View all users
SELECT * FROM users;

-- Count active users
SELECT COUNT(*) FROM users WHERE is_active = true;

-- Find users by email domain
SELECT * FROM users WHERE email LIKE '%@example.com';
```

## Troubleshooting

### Common Issues

1. **Port Already in Use**
   ```
   Solution: Change port in application.yml or kill process using port 8686
   ```

2. **JAXB Context Creation Failed**
   ```
   Solution: Ensure all DTO classes use javax.xml.bind.annotation imports
   ```

3. **Cannot Access WSDL**
   ```
   Solution: Verify application started successfully and check firewall settings
   ```

4. **Authentication Failed**
   ```
   Solution: Ensure username='admin' and password='admin123' in delete requests
   ```

### Debug Mode
Run with debug enabled:
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--debug"
```

### Logging Configuration
Add to application.yml for detailed logs:
```yaml
logging:
  level:
    org.apache.cxf: DEBUG
    org.example.xmlsoapdemo: DEBUG
```

## Performance Testing

### Load Testing with JMeter
Create a JMeter test plan:
1. Add Thread Group (10 users, 5 seconds ramp-up)
2. Add HTTP Request sampler
3. Configure SOAP request body
4. Add listeners for results

### Monitoring
- Use Spring Boot Actuator endpoints
- Monitor H2 database performance
- Check CXF metrics

## Security Considerations

- Authentication is basic (demo purposes only)
- No HTTPS configured (add SSL for production)
- Database is in-memory (use persistent DB for production)
- No rate limiting implemented
- Consider adding OAuth2 or JWT for production use

## Contributing

1. Fork the repository
2. Create feature branch
3. Add comprehensive tests
4. Submit pull request with detailed description

## License

This project is licensed under the MIT License - see LICENSE file for details.

---

**Project Status**: Active Development  
**Last Updated**: September 2025  
**Version**: 1.0.0