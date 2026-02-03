package com.wompi.models;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TransaccionNequiModel {
    private String acceptance_token;
    private Long amount_in_cents;
    private String currency;
    private String customer_email;
    private PaymentMethod payment_method;
    private String reference;
    private String signature;

    @Data
    @Builder
    public static class PaymentMethod {
        private String type;
        private String phone_number;
    }
}
