package com.DM.CRM.controller;

import com.DM.CRM.dto.responseDto.ApiResponse;
import com.DM.CRM.service.PaymentWebhookService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Public (SecurityConfig permits /api/webhooks/**). No login: the X-Razorpay-Signature header is checked first thing in
 * PaymentWebhookService. The body is taken as raw text because the signature is calculated over the exact bytes sent.
 */
@RestController
@RequestMapping("/api/webhooks/razorpay")
public class PaymentWebhookController {

    private final PaymentWebhookService paymentWebhookService;

    public PaymentWebhookController(PaymentWebhookService paymentWebhookService) {
        this.paymentWebhookService = paymentWebhookService;
    }

    @PostMapping
    public ApiResponse<Void> receive(@RequestBody String body,
                                     @RequestHeader(name = "X-Razorpay-Signature", required = false) String signature) {
        paymentWebhookService.receive(body, signature);
        return ApiResponse.success(null, "Received");
    }
}