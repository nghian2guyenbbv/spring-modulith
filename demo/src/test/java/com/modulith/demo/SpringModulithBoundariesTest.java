package com.modulith.demo;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.modulith.core.ApplicationModules;
import org.springframework.modulith.docs.Documenter;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
public class SpringModulithBoundariesTest {
  @Test
  public void verifyModuleBoundaries() {
    var module = ApplicationModules.of(SpringModuliApplication.class);
    module.verify()
        .detectViolations().filter(violation -> violation.getMessage() != null)
        .throwIfPresent();
    var diagramStyle = Documenter.DiagramOptions.DiagramStyle.UML;
    var diagram = Documenter.DiagramOptions.defaults().withStyle(diagramStyle);
    new Documenter(module)
        .writeModulesAsPlantUml(diagram)
        .writeIndividualModulesAsPlantUml();
  }

}
