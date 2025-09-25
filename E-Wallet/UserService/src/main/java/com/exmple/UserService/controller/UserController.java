package com.exmple.UserService.controller;


import com.exmple.UserService.model.User;
import com.exmple.UserService.request.OTPVerificationRequest;
import com.exmple.UserService.request.OTPVerificationResponse;
import com.exmple.UserService.request.UserCreationRequest;
import com.exmple.UserService.response.UserCreationAcknowledgement;
import com.exmple.UserService.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user-service")
public class UserController {

    @Autowired
    UserService userService;

    @PostMapping("/onboard/user")
    public ResponseEntity<UserCreationAcknowledgement> onboardNewUser(@RequestBody @Valid UserCreationRequest userCreationRequest){
        UserCreationAcknowledgement userCreationAcknowledgement = new UserCreationAcknowledgement();
    if(!userCreationRequest.getEmail().contains("@")){
        userCreationAcknowledgement.setMessage("Please pass valid email");
    }else if(!userCreationRequest.getDob().contains("/")){
        userCreationAcknowledgement.setMessage("Please pass Correct DOB");
    } else if (userCreationRequest.getMobileNo().length() >9 && userCreationRequest.getMobileNo().length()<14 ) {
        userCreationAcknowledgement.setMessage(" Invalid Mobile No ");
    }

    userCreationAcknowledgement = userService.onboardNewUSer(userCreationRequest);
    return  new ResponseEntity<>(userCreationAcknowledgement, HttpStatus.OK);
    }

    @PostMapping("/validate/otp")
    public ResponseEntity<OTPVerificationResponse> validateOTPAndSaveUser(@RequestBody OTPVerificationRequest otpVerificationRequest){

        User user = userService.validateAndSaveUser(otpVerificationRequest);
        OTPVerificationResponse otpVerificationResponse = new OTPVerificationResponse();
        otpVerificationResponse.setStatus("SUCCESS");
        if(user==null){
            otpVerificationResponse.setStatus("FAILED");
        }
        otpVerificationResponse.setSavedUser(user);
        return new ResponseEntity<>(otpVerificationResponse,HttpStatus.OK);
    }


    @GetMapping("/validate/user/{userId}")
    public String validateUser(@PathVariable("userId") String userId){
        System.out.println("Request received");
        return userService.fetchAndReturnUser(userId);
    }
}
