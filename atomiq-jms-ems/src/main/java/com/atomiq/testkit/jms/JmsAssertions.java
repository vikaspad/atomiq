package com.atomiq.testkit.jms;

import jakarta.jms.*;
import static org.assertj.core.api.Assertions.assertThat;

public final class JmsAssertions {
  public static void assertText(Message m, String contains) {
    try {
      assertThat(m).isInstanceOf(TextMessage.class);
      assertThat(((TextMessage)m).getText()).contains(contains);
    } catch (JMSException e) { throw new AssertionError(e); }
  }
}
