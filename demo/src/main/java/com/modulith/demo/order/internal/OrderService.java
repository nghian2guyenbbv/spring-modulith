package com.modulith.demo.order.internal;

import com.modulith.demo.order.event.OrderConfirmationEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {

  private final ApplicationEventPublisher publisher;
  public void completeOrderAndSendEmail() {
    System.out.print("We complete order");
    publisher.publishEvent(new OrderConfirmationEvent("Me", "My_Friend", "Fake order"));
  }

}
