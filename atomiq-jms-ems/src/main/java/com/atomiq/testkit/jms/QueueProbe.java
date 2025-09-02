package com.atomiq.testkit.jms;

import jakarta.jms.*;
import org.awaitility.Awaitility;
import java.time.Duration;
import java.util.Optional;

public final class QueueProbe {
  private final ConnectionFactory cf; private final String queue;
  public QueueProbe(ConnectionFactory cf, String queue) { this.cf = cf; this.queue = queue; }

  public Optional<Message> poll(Duration timeout) {
    try (JMSContext ctx = cf.createContext(JMSContext.AUTO_ACKNOWLEDGE)) {
      Queue q = ctx.createQueue(queue);
      long end = System.currentTimeMillis() + timeout.toMillis();
      while (System.currentTimeMillis() < end) {
        Message m = ctx.createConsumer(q).receive(100);
        if (m != null) return Optional.of(m);
      }
      return Optional.empty();
    }
  }

  public void awaitCount(int expected, Duration timeout) {
    Awaitility.await().atMost(timeout).until(() -> count() >= expected);
  }

  public int count() {
    try (JMSContext ctx = cf.createContext(JMSContext.AUTO_ACKNOWLEDGE)) {
      int c = 0; Queue q = ctx.createQueue(queue); Message m;
      while ((m = ctx.createConsumer(q).receiveNoWait()) != null) c++;
      return c;
    }
  }
}
