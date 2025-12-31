package com.modulith.demo.product.api;

import com.modulith.demo.product.internal.Price;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Product {
  private Integer id;
  private String name;
  private String type;
  private Price price;
}
