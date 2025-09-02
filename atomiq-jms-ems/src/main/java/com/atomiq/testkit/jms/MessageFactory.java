package com.atomiq.testkit.jms;

import jakarta.jms.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.jms.IllegalStateException;

public final class MessageFactory {
  private static final ObjectMapper M = new ObjectMapper();

  public static TextMessage json(JMSContext ctx, Object value) throws IllegalStateException {
    try { return ctx.createTextMessage(M.writeValueAsString(value)); }
    catch(Exception e) { throw new IllegalStateException(e.toString()); }
  }

  public static BytesMessage bytes(JMSContext ctx, byte[] data) throws IllegalStateException {
    BytesMessage b = ctx.createBytesMessage();
    try { b.writeBytes(data); return b; } catch (JMSException e) { throw new IllegalStateException(e.toString()); }
  }
}
