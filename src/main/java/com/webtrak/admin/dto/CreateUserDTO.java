package com.webtrak.admin.dto;

import com.webtrak.admin.model.UserStatus;
import com.webtrak.admin.model.UserType;
import lombok.Data;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Data
public class CreateUserDTO {

    @NotBlank
    @Email
    private String email;

    private String employeeId;

    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    private UserType userType = UserType.EMPLOYEE; // default

    private UserStatus status = UserStatus.ACTIVE; // default
}
