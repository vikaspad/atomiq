package com.atomiq.testkit.kafka;

import org.springframework.kafka.test.EmbeddedKafkaBroker;
import org.springframework.kafka.test.EmbeddedKafkaKraftBroker;

/**
 * Minimal embedded Kafka harness using Spring Kafka 3.1+ (KRaft).
 * Requires dependency: org.springframework.kafka:spring-kafka-test
 */
public final class KafkaTestHarness implements AutoCloseable {

  private final int partitions;
  private final String[] topics;
  private EmbeddedKafkaBroker broker;

  public KafkaTestHarness(int partitions, String... topics) {
    this.partitions = Math.max(1, partitions);
    this.topics = topics == null ? new String[0] : topics.clone();
  }

  /** Convenience factory with 1 partition. */
  public static KafkaTestHarness withTopics(String... topics) {
    return new KafkaTestHarness(1, topics);
  }

  /** Start the embedded Kafka broker. */
  public KafkaTestHarness start() {
    if (broker == null) {
      broker = new EmbeddedKafkaKraftBroker(1, partitions, topics);
      broker.afterPropertiesSet(); // boot
    }
    return this;
  }

  /** Bootstrap servers string for producers/consumers. */
  public String bootstrapServers() {
    ensureStarted();
    return broker.getBrokersAsString();
  }

  private void ensureStarted() {
    if (broker == null) {
      throw new IllegalStateException("Broker not started. Call start() first.");
    }
  }

  @Override
  public void close() {
    if (broker != null) {
      broker.destroy(); // shutdown
      broker = null;
    }
  }
}