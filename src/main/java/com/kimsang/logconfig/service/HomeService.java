package com.kimsang.logconfig.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class HomeService {
  private final Logger log = LoggerFactory.getLogger(HomeService.class);

  public String sayHello() {
    log.error("SERVICE_ERROR: sayHello");
    log.warn("SERVICE_WARN: sayHello");
    log.info("SERVICE_INFO: sayHello");
    log.debug("SERVICE_DEBUG: sayHello");

    return "Hello";
  }
}
