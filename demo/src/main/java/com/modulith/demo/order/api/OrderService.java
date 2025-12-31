package com.modulith.demo.order.api;

import com.modulith.demo.article.api.ArticleSearchService;
import com.modulith.demo.notification.api.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {
  private final NotificationService notificationService;
  private final ArticleSearchService articleSearchService;

  private final ApplicationEventPublisher publisher;
  public void completeOrderAndSendEmail() {
    System.out.print("We complete order");
    articleSearchService.searchArticle();
    notificationService.notificationSms();
    publisher.publishEvent(new OrderConfirmationEvent("Me", "My_Friend", "Fake order"));
  }

}
