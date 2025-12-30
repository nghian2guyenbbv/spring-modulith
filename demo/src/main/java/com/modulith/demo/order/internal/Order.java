package com.modulith.demo.order.internal;

import com.modulith.demo.product.Product;
import com.modulith.demo.product.internal.Price;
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
