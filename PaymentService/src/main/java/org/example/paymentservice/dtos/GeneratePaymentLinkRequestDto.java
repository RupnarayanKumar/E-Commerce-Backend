package org.example.paymentservice.dtos;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class GeneratePaymentLinkRequestDto {
    private Long orderId;

}
