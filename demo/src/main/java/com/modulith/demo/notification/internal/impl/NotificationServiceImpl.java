package com.modulith.demo.notification.internal.impl;

import com.modulith.demo.notification.internal.NotificationService;
import org.springframework.stereotype.Service;

@Service
public class NotificationServiceImpl implements NotificationService {
  @Override
  public String notificationSms() {
    return "Send Sms";
  }
}
