package com.modulith.demo.order.internal;

import com.modulith.demo.notification.internal.NotificationService;
import com.modulith.demo.order.api.OrderConfirmationEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {
  private final NotificationService notificationService;

  private final ApplicationEventPublisher publisher;
  public void completeOrderAndSendEmail() {
    System.out.print("We complete order");
    notificationService.notificationSms();
    publisher.publishEvent(new OrderConfirmationEvent("Me", "My_Friend", "Fake order"));
  }

}
