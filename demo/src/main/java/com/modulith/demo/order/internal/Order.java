package com.modulith.demo.order.internal;

import com.modulith.demo.product.api.Product;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Order {
  private String orderNumber;
  private Double total;
  //private Price price;
  private Product product;
}
