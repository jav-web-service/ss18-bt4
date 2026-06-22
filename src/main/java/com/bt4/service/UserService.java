package com.bt4.service;

import com.bt4.model.Role;
import com.bt4.model.User;

public interface UserService {
    User changeRole(Long id, Role role);
    User getCurrentUser();
}
