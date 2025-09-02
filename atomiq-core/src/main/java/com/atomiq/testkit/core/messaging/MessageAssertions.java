package com.atomiq.testkit.core.messaging;

import static org.assertj.core.api.Assertions.assertThat;

public final class MessageAssertions {
  public static void contains(String payload, String snippet) {
    assertThat(payload).contains(snippet);
  }
}
