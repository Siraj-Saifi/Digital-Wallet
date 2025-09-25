package com.exmple.NotificationService.otp;


import com.exmple.NotificationService.worker.Worker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/notification")
public class OTPController {

    @Autowired
   // @Qualifier("otpWorker")
    Worker worker;

    @PostMapping("/generate/otp/{email}")
    public String genrateOTP(@PathVariable("email")String email){

        if(email == null || email.length() == 0){
            return "NOT_SENT";

        }

        worker.sendNotification(email);
        return "OK";


    }


}
