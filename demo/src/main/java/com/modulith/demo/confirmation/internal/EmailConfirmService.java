package com.modulith.demo.confirmation.internal;

import org.springframework.stereotype.Service;

@Service
public class EmailConfirmService {
  public void sendEmail(String sender, String receiver, final String content) {
    System.out.print("Email was send from" + sender + " to " + receiver + " with content: " + content);

  }
}
