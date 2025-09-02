package com.atomiq.testkit.restfake;

import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.client.WireMock;
import com.github.tomakehurst.wiremock.core.WireMockConfiguration;
import java.io.Closeable;

public final class RestFakeServer implements Closeable {
  private final WireMockServer server;

  private RestFakeServer(int port) {
    this.server = new WireMockServer(WireMockConfiguration.options().port(port));
    this.server.start();
  }

  public static RestFakeServer onRandomPort() { return new RestFakeServer(0); }
  public int port() { return server.port(); }
  public RestStubBuilder stub() { return new RestStubBuilder(server); }
  public void reset() { server.resetAll(); }
  @Override public void close() { server.stop(); }
}
