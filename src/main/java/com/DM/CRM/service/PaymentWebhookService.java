package com.DM.CRM.service;

/**
 * Razorpay webhook. Public URL, no signed-in user: the X-Razorpay-Signature check is the only door and is done first.
 * Only "payment_link.paid" is handled, every other event is ignored with a normal answer.
 */
public interface PaymentWebhookService {

    void receive(String rawBody, String signatureHeader);
}