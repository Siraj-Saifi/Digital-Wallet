package com.exmple.NotificationService.worker;

import com.exmple.NotificationService.redis.RedisUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component("otpWorker")
public class OTPWorker implements Worker {

    @Autowired
    JavaMailSender javaMailSender;

    @Autowired
    RedisUtil redisUtil;

    //@Override
    public void sendNotification(String email) {
        String otp = genraterOTP();
        SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
        simpleMailMessage.setSubject("OTP Verification");
        simpleMailMessage.setText("Your one Time OTP for account creation is "+otp+" It is valid for 5 minutes");
        simpleMailMessage.setFrom("mohd.sirajuddin20100048778@gmail.com");
        simpleMailMessage.setTo(email);
        redisUtil.setData(email+"OTP", otp);

        javaMailSender.send(simpleMailMessage);
        System.out.println("OTP sent ");

    }


    public String genraterOTP(){
        StringBuilder stringBuilder = new StringBuilder();
        for(int i = 1; i <= 6; i++){
            int num = (int) (Math.random()*10);
            stringBuilder.append(num);
        }

        return stringBuilder.toString();
    }

}
