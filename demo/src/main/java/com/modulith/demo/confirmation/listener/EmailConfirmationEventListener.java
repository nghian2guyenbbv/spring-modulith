package com.modulith.demo.confirmation.listener;

import com.modulith.demo.confirmation.internal.EmailConfirmService;
import com.modulith.demo.order.event.OrderConfirmationEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.event.TransactionalEventListener;
import org.springframework.util.Assert;

@Service
@RequiredArgsConstructor
public class EmailConfirmationEventListener {
  private final EmailConfirmService mailService;
  //@TransactionalEventListener(fallbackExecution = true)
  @EventListener
  @Async
  public void sendEmail(OrderConfirmationEvent event) {
    Assert.notNull(event.getSender(), "Sender cant be null");
    mailService.sendEmail(event.getSender(), event.getReceiver(), event.getContent());

  }
}
