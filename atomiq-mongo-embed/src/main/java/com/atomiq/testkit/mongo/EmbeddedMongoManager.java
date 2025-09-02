package com.atomiq.testkit.mongo;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import org.testcontainers.containers.MongoDBContainer;
import org.testcontainers.utility.DockerImageName;

public final class EmbeddedMongoManager implements AutoCloseable {
  private MongoDBContainer container;
  private MongoClient client;

  public EmbeddedMongoManager start() {
    // Pin a stable image your team supports
    container = new MongoDBContainer(DockerImageName.parse("mongo:6.0"));
    container.start();

    // Testcontainers 1.20+: getConnectionString(); older 1.19- use getReplicaSetUrl()
    String uri;
    try {
      uri = (String) MongoDBContainer.class
              .getMethod("getConnectionString")
              .invoke(container);
    } catch (ReflectiveOperationException e) {
      // Fallback for older versions
      uri = container.getReplicaSetUrl();
    }

    client = MongoClients.create(uri);
    return this;
  }

  public MongoClient client() { return client; }
  public String connectionString() {
    try {
      return (String) MongoDBContainer.class
              .getMethod("getConnectionString")
              .invoke(container);
    } catch (ReflectiveOperationException e) {
      return container.getReplicaSetUrl();
    }
  }

  @Override public void close() {
    if (client != null) client.close();
    if (container != null) container.stop();
  }
}
