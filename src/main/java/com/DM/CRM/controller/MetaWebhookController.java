package com.DM.CRM.controller;

import com.DM.CRM.dto.responseDto.ApiResponse;
import com.DM.CRM.service.MetaWebhookService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Public (SecurityConfig permits /api/webhooks/**). No login: the verify token (GET) and the
 * X-Hub-Signature-256 header (POST) are checked first thing in MetaWebhookService.
 * The body is taken as raw text because the signature is calculated over the exact bytes Meta sent.
 */
@RestController
@RequestMapping("/api/webhooks/meta/leads")
public class MetaWebhookController {

    private final MetaWebhookService metaWebhookService;

    public MetaWebhookController(MetaWebhookService metaWebhookService) {
        this.metaWebhookService = metaWebhookService;
    }

    /** Meta calls this once when the webhook URL is saved in the Meta app. The challenge must come back as plain text. */
    @GetMapping
    public ResponseEntity<String> verify(@RequestParam(name = "hub.mode", required = false) String mode,
                                         @RequestParam(name = "hub.verify_token", required = false) String verifyToken,
                                         @RequestParam(name = "hub.challenge", required = false) String challenge) {
        String answer = metaWebhookService.verify(mode, verifyToken, challenge);
        return ResponseEntity.ok().contentType(MediaType.TEXT_PLAIN).body(answer == null ? "" : answer);
    }

    @PostMapping
    public ApiResponse<Void> receive(@RequestBody String body,
                                     @RequestHeader(name = "X-Hub-Signature-256", required = false) String signature) {
        metaWebhookService.receive(body, signature);
        return ApiResponse.success(null, "Received");
    }
}
