package com.modulith.demo.confirmation.internal;

import com.modulith.demo.confirmation.api.EmailConfirmService;
import org.springframework.stereotype.Service;

@Service
public class EmailConfirmServiceImpl implements EmailConfirmService {
  public void sendEmail(String sender, String receiver, final String content) {
    System.out.print("Email was send from" + sender + " to " + receiver + " with content: " + content);

  }
}
