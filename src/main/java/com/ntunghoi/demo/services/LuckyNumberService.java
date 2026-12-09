package com.ntunghoi.demo.services;

import java.util.concurrent.ThreadLocalRandom;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class LuckyNumberService {
  private static final Logger logger = LoggerFactory.getLogger(LuckyNumberService.class);

  public int genernate(int from, int to) {
    logger.info("Generate lucky number from %d to %d".formatted(from, to));
    return ThreadLocalRandom.current().nextInt(from, to + 1);
  }
}
