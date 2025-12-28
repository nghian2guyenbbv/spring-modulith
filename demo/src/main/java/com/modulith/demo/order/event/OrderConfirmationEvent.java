package com.modulith.demo.order.event;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderConfirmationEvent {
  private String sender;
  private String receiver;
  private String content;
}
