package com.exmple.UserService.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class OTPVerificationRequest {

    String mobile;
    String otp;
    String email;
}
