package com.kimsang.logconfig.controller;

import com.kimsang.logconfig.service.HomeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/home")
@RequiredArgsConstructor
public class HomeController {
  private final HomeService homeService;

  @GetMapping
  public String sayHello() {
    log.error("CONTROLLER_ERROR: sayHello");
    log.warn("CONTROLLER_WARN: sayHello");
    log.info("CONTROLLER_INFO: sayHello");
    log.debug("CONTROLLER_DEBUG: sayHello");

    return homeService.sayHello();
  }
}

