package com.modulith.demo;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.modulith.core.ApplicationModules;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
public class SpringModulithBoundariesTest {
  @Test
  public void verifyModuleBoundaries() {
    ApplicationModules module = ApplicationModules.of(SpringModuliApplication.class);
    module.verify();
  }

}
