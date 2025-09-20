package org.example.xmlsoapdemo.service;

import org.example.xmlsoapdemo.dto.*;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;

@WebService
public interface UserSoapService {

    @WebMethod
    GetAllUsersResponse getAllUsers(@WebParam(name = "request") GetAllUsersRequest request);

    @WebMethod
    GetUserByIdResponse getUserById(@WebParam(name = "request") GetUserByIdRequest request);

    @WebMethod
    CreateUserResponse createUser(@WebParam(name = "request") CreateUserRequest request);

    @WebMethod
    UpdateUserResponse updateUser(@WebParam(name = "request") UpdateUserRequest request);

    @WebMethod
    DeleteUserResponse deleteUser(@WebParam(name = "request") DeleteUserRequest request);

    GetAllUsersResponse searchUsers(SearchUsersRequest request);

    GetAllUsersResponse getActiveUsers(GetActiveUsersRequest request);

}