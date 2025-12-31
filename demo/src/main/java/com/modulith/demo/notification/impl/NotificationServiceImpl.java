package com.modulith.demo.notification.impl;

import com.modulith.demo.notification.api.NotificationService;
import org.springframework.stereotype.Service;

@Service
public class NotificationServiceImpl implements NotificationService {
  @Override
  public String notificationSms() {
    return "Send Sms";
  }
}
