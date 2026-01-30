package com.webtrak.admin.service;

import com.webtrak.admin.dto.CreateUserDTO;
import com.webtrak.admin.model.User;

public interface UserService {

    User createUser(CreateUserDTO dto, String adminPassword);

    User getUserByEmail(String email);

    User getUserByEmployeeId(String employeeId);
}
