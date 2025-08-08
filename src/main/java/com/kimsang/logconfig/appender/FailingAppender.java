package com.kimsang.logconfig.appender;

import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.AppenderBase;
import org.apache.logging.log4j.LoggingException;

public class FailingAppender extends AppenderBase<ILoggingEvent> {
  @Override
  protected void append(ILoggingEvent event) throws LoggingException {
    if (event.getFormattedMessage().contains("sayHello")) {
      throw new LoggingException("Failing appender");
    }
  }
}
