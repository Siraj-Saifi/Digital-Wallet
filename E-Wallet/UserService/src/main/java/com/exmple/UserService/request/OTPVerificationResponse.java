package com.exmple.UserService.request;

import com.exmple.UserService.model.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OTPVerificationResponse {

    User savedUser;
    String status;
}
