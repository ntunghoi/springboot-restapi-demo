package com.ntunghoi.bdd.steps;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import com.ntunghoi.demo.services.LuckyNumberService;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LuckyNumberServiceSteps {
  private static final Logger logger = LoggerFactory.getLogger(LuckyNumberServiceSteps.class);

  private LuckyNumberService luckyNumberService;

  @Autowired
  public LuckyNumberServiceSteps(LuckyNumberService luckyNumberService) {
    this.luckyNumberService = luckyNumberService;
  }

  private int from, to, luckyNumber;

  @Given("the range is from {int} to {int}")
  public void theRangeIs(int from, int to) {
    logger.info("from: %d / to: %d".formatted(from, to));
    this.from = from;
    this.to = to;
  }

  @When("I want to get a lucky number")
  public void iWantToGetALuckyNumber() {
    luckyNumber = this.luckyNumberService.genernate(from, to);
    logger.info("Lucky Number: %d".formatted(luckyNumber));
  }

  @Then("a lucky number within the range is generated")
  public void aLuckyNumberWithinTheRangeIsGenerated() {
    assert (luckyNumber >= from);
    assert (luckyNumber < to);
  }
}
