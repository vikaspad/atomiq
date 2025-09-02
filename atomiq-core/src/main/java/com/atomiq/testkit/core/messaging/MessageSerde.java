package com.atomiq.testkit.core.messaging;

import com.fasterxml.jackson.databind.ObjectMapper;

public final class MessageSerde {
  private static final ObjectMapper M = new ObjectMapper();
  public static String toJson(Object o) {
    try { return M.writeValueAsString(o); } catch (Exception e) { throw new IllegalStateException(e); }
  }
}
