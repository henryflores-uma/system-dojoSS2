package com.dojo.system.service;

import com.dojo.system.dto.LoginRequest;
import com.dojo.system.dto.LoginResponse;

public interface IAutenticacionServicio {
    LoginResponse login(LoginRequest request);
}
