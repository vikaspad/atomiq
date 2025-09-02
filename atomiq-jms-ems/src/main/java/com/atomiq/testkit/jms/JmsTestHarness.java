package com.atomiq.testkit.jms;

import jakarta.jms.ConnectionFactory;
import jakarta.jms.JMSContext;

import org.apache.activemq.artemis.api.core.TransportConfiguration;
import org.apache.activemq.artemis.api.core.QueueConfiguration;
import org.apache.activemq.artemis.core.config.Configuration;
import org.apache.activemq.artemis.core.config.impl.ConfigurationImpl;
import org.apache.activemq.artemis.core.remoting.impl.invm.InVMAcceptorFactory;
import org.apache.activemq.artemis.core.remoting.impl.invm.InVMConnectorFactory;
import org.apache.activemq.artemis.core.server.ActiveMQServer;
import org.apache.activemq.artemis.core.server.ActiveMQServers;
import org.apache.activemq.artemis.jms.client.ActiveMQConnectionFactory;

/**
 * Minimal, dependency-light JMS test harness:
 *  - No JUnit dependency
 *  - In-VM embedded Artemis broker (no TCP ports)
 *  - Jakarta JMS API
 *
 * Maven (compile scope):
 *   org.apache.activemq:artemis-jms-client
 *   org.apache.activemq:artemis-core
 *   org.apache.activemq:artemis-server
 */
public final class JmsTestHarness implements AutoCloseable {

  private final int serverId;
  private ActiveMQServer server;
  private ConnectionFactory cf;

  /** Creates a harness with in-VM server id 0. */
  public JmsTestHarness() { this(0); }

  /** Creates a harness with a specific in-VM server id (use different ids to run multiple brokers). */
  public JmsTestHarness(int serverId) { this.serverId = serverId; }

  /** Start the embedded Artemis server and expose a JMS ConnectionFactory. */
  public synchronized JmsTestHarness start() {
    if (server != null && server.isStarted()) return this;

    try {
      // Core server configuration: in-VM acceptor/connector, no persistence, no security
      TransportConfiguration acceptor = new TransportConfiguration(InVMAcceptorFactory.class.getName());
      TransportConfiguration connector = new TransportConfiguration(InVMConnectorFactory.class.getName());

      Configuration cfg = new ConfigurationImpl()
              .setPersistenceEnabled(false)
              .setSecurityEnabled(false)
              .addAcceptorConfiguration(acceptor)
              .addConnectorConfiguration("in-vm", connector);

      server = ActiveMQServers.newActiveMQServer(cfg);
      server.start();

      // JMS client connects via the in-VM transport using vm://<serverId>
      this.cf = new ActiveMQConnectionFactory("vm://" + serverId);
      return this;
    } catch (Exception e) {
      throw new IllegalStateException("Failed to start embedded Artemis server", e);
    }
  }

  /** Returns the Jakarta JMS ConnectionFactory. */
  public ConnectionFactory getConnectionFactory() {
    ensureStarted();
    return cf;
  }

  /** Convenience for creating a non-durable ANYCAST queue (address == queue name). */
  public void createQueue(String name) {
    ensureStarted();
    try {
      server.createQueue(new QueueConfiguration(name).setAddress(name).setDurable(false));
    } catch (Exception e) {
      throw new IllegalStateException("Failed to create queue: " + name, e);
    }
  }

  /** Convenience for obtaining a JMSContext for quick send/receive in tests. */
  public JMSContext newContext() {
    ensureStarted();
    return cf.createContext(JMSContext.AUTO_ACKNOWLEDGE);
  }

  private void ensureStarted() {
    if (server == null || !server.isStarted()) {
      throw new IllegalStateException("Broker not started. Call start() first.");
    }
  }

  @Override
  public synchronized void close() {
    try {
      if (server != null) {
        server.stop();
        server = null;
      }
    } catch (Exception e) {
      throw new IllegalStateException("Failed to stop embedded Artemis server", e);
    }
  }
}