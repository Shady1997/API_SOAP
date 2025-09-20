package org.example.xmlsoapdemo.service.impl;

import org.example.xmlsoapdemo.dto.*;
import org.example.xmlsoapdemo.entity.User;
import org.example.xmlsoapdemo.service.UserService;
import org.example.xmlsoapdemo.service.UserSoapService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.jws.WebService;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@WebService(
        targetNamespace = "http://example.com/userservice",
        endpointInterface = "org.example.xmlsoapdemo.service.UserSoapService",
        serviceName = "UserSoapService",
        portName = "UserSoapPort"
)
public class UserSoapServiceImpl implements UserSoapService {

    @Autowired
    private UserService userService;

    @Override
    public GetAllUsersResponse getAllUsers(GetAllUsersRequest request) {
        try {
            List<User> users = userService.getAllUsers();
            List<UserDto> userDtos = users.stream()
                    .map(this::convertToDto)
                    .collect(Collectors.toList());
            return new GetAllUsersResponse(userDtos);
        } catch (Exception e) {
            System.err.println("Error in getAllUsers: " + e.getMessage());
            return new GetAllUsersResponse(List.of());
        }
    }

    @Override
    public GetUserByIdResponse getUserById(GetUserByIdRequest request) {
        try {
            if (request.getUserId() == null) {
                return GetUserByIdResponse.error("User ID is required");
            }

            Optional<User> user = userService.getUserById(request.getUserId());
            if (user.isPresent()) {
                UserDto userDto = convertToDto(user.get());
                return new GetUserByIdResponse(userDto);
            } else {
                return GetUserByIdResponse.error("User not found with id: " + request.getUserId());
            }
        } catch (Exception e) {
            System.err.println("Shady-Error in getUserById: " + e.getMessage());
            return GetUserByIdResponse.error("Error retrieving user: " + e.getMessage());
        }
    }

    @Override
    public CreateUserResponse createUser(CreateUserRequest request) {
        try {
            if (request.getUser() == null) {
                return CreateUserResponse.error("User data is required");
            }

            UserDto userDto = request.getUser();

            if (userDto.getName() == null || userDto.getName().trim().isEmpty()) {
                return CreateUserResponse.error("User name is required");
            }
            if (userDto.getEmail() == null || userDto.getEmail().trim().isEmpty()) {
                return CreateUserResponse.error("User email is required");
            }

            User user = convertToEntity(userDto);
            User createdUser = userService.createUser(user);
            UserDto createdUserDto = convertToDto(createdUser);
            return new CreateUserResponse(createdUserDto);
        } catch (RuntimeException e) {
            System.err.println("Runtime error in createUser: " + e.getMessage());
            return CreateUserResponse.error(e.getMessage());
        } catch (Exception e) {
            System.err.println("Error in createUser: " + e.getMessage());
            return CreateUserResponse.error("Error creating user: " + e.getMessage());
        }
    }

    @Override
    public UpdateUserResponse updateUser(UpdateUserRequest request) {
        try {
            if (request.getUserId() == null) {
                return UpdateUserResponse.error("User ID is required");
            }
            if (request.getUser() == null) {
                return UpdateUserResponse.error("User data is required");
            }

            UserDto userDto = request.getUser();

            if (userDto.getName() == null || userDto.getName().trim().isEmpty()) {
                return UpdateUserResponse.error("User name is required");
            }
            if (userDto.getEmail() == null || userDto.getEmail().trim().isEmpty()) {
                return UpdateUserResponse.error("User email is required");
            }

            User user = convertToEntity(userDto);
            User updatedUser = userService.updateUser(request.getUserId(), user);
            UserDto updatedUserDto = convertToDto(updatedUser);
            return new UpdateUserResponse(updatedUserDto);
        } catch (RuntimeException e) {
            System.err.println("Runtime error in updateUser: " + e.getMessage());
            return UpdateUserResponse.error(e.getMessage());
        } catch (Exception e) {
            System.err.println("Error in updateUser: " + e.getMessage());
            return UpdateUserResponse.error("Error updating user: " + e.getMessage());
        }
    }

    @Override
    public DeleteUserResponse deleteUser(DeleteUserRequest request) {
        try {
            if (request.getUserId() == null) {
                return DeleteUserResponse.error("User ID is required");
            }

            if (!isAuthenticated(request.getUsername(), request.getPassword())) {
                return DeleteUserResponse.error("Unauthorized. Please provide valid credentials (username: admin, password: admin123).");
            }

            userService.deleteUser(request.getUserId());
            return new DeleteUserResponse("User with ID " + request.getUserId() + " has been deleted successfully");
        } catch (RuntimeException e) {
            System.err.println("Runtime error in deleteUser: " + e.getMessage());
            return DeleteUserResponse.error(e.getMessage());
        } catch (Exception e) {
            System.err.println("Error in deleteUser: " + e.getMessage());
            return DeleteUserResponse.error("Error deleting user: " + e.getMessage());
        }
    }

    @Override
    public GetAllUsersResponse searchUsers(SearchUsersRequest request) {
        try {
            if (request.getName() == null || request.getName().trim().isEmpty()) {
                return new GetAllUsersResponse(List.of());
            }

            List<User> users = userService.searchUsersByName(request.getName());
            List<UserDto> userDtos = users.stream()
                    .map(this::convertToDto)
                    .collect(Collectors.toList());
            return new GetAllUsersResponse(userDtos);
        } catch (Exception e) {
            System.err.println("Error in searchUsers: " + e.getMessage());
            return new GetAllUsersResponse(List.of());
        }
    }

    @Override
    public GetAllUsersResponse getActiveUsers(GetActiveUsersRequest request) {
        try {
            List<User> users = userService.getActiveUsers();
            List<UserDto> userDtos = users.stream()
                    .map(this::convertToDto)
                    .collect(Collectors.toList());
            return new GetAllUsersResponse(userDtos);
        } catch (Exception e) {
            System.err.println("Error in getActiveUsers: " + e.getMessage());
            return new GetAllUsersResponse(List.of());
        }
    }

    private UserDto convertToDto(User user) {
        return new UserDto(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPhone(),
                user.getAddress(),
                user.getActive()
        );
    }

    private User convertToEntity(UserDto userDto) {
        User user = new User();
        user.setId(userDto.getId());
        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());
        user.setPhone(userDto.getPhone());
        user.setAddress(userDto.getAddress());
        user.setActive(userDto.getActive() != null ? userDto.getActive() : true);
        return user;
    }

    private boolean isAuthenticated(String username, String password) {
        return "admin".equals(username) && "admin123".equals(password);
    }
}