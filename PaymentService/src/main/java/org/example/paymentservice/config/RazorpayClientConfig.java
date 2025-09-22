package org.example.paymentservice.config;

import lombok.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.validation.annotation.Validated;

public class RazorpayClientConfig {
    @Value("${razorpay.key.id")
    private String razorpayKeyId;

    @Value("${razorpay.key.secret}")
    private String razorpayKeySecret;
    @Bean
    public RazorpayClient createRazorpayClient() throws RazorpayException {

        System.out.println("Adding a random print statement to test git commands.");

        return new RazorpayClient(razorpayKeyId, razorpayKeySecret);
    }
}
