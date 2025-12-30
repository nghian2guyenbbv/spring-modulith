package com.modulith.demo.confirmation.api;

public interface EmailConfirmService {
  void sendEmail(String sender, String receiver, final String content);
}
