package com.modulith.demo.product.internal;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Price {
  private Integer productId;
  private Double netPrice;
  private Double grossPrice;
}
