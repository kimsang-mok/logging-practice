package com.kimsang.logconfig.appender;

import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.Appender;
import ch.qos.logback.core.AppenderBase;
import org.apache.logging.log4j.LoggingException;

public class FallbackAppender extends AppenderBase<ILoggingEvent> {
  private FailingAppender primary;
  private Appender<ILoggingEvent> fallback;

  public void setPrimary(FailingAppender primary) {
    this.primary = primary;
  }

  public void setFallback(Appender<ILoggingEvent> fallback) {
    this.fallback = fallback;
  }

  @Override
  protected void append(ILoggingEvent event) {
    try {
      primary.append(event);
    } catch (LoggingException ex) {
      if (fallback != null) fallback.doAppend(event);
    }
  }
}
