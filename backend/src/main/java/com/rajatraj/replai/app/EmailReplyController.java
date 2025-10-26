package com.rajatraj.replai.app;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reply")
@CrossOrigin("*")
public class EmailReplyController {
    private final EmailReplyService emailReplyService;

    public EmailReplyController(EmailReplyService emailReplyService) {
        this.emailReplyService = emailReplyService;
    }


    @PostMapping("/generate")
    public ResponseEntity<String> generateReply(@RequestBody EmailRequest emailRequest) {
        String response = emailReplyService.generateEmailReply(emailRequest);
        return ResponseEntity.ok(response);
    }
}
