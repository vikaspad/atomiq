package com.atomiq.testkit.restfake;

import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.client.MappingBuilder;

public final class RestStubBuilder {
  private final WireMockServer server;
  private String method = "GET";
  private String path = "/";
  private int status = 200;
  private String body = "";

  public RestStubBuilder(WireMockServer server) { this.server = server; }

  public RestStubBuilder get(String path)  { this.method = "GET";  this.path = path; return this; }
  public RestStubBuilder post(String path) { this.method = "POST"; this.path = path; return this; }
  public RestStubBuilder status(int code)  { this.status = code;  return this; }
  public RestStubBuilder body(String body) { this.body = body;    return this; }

  public void register() {
    MappingBuilder mb = switch (method) {
      case "GET"  -> com.github.tomakehurst.wiremock.client.WireMock.get(
              com.github.tomakehurst.wiremock.client.WireMock.urlEqualTo(path));
      case "POST" -> com.github.tomakehurst.wiremock.client.WireMock.post(
              com.github.tomakehurst.wiremock.client.WireMock.urlEqualTo(path));
      default     -> throw new IllegalArgumentException("Unsupported method: " + method);
    };

    server.stubFor(mb.willReturn(
            com.github.tomakehurst.wiremock.client.WireMock.aResponse()
                    .withStatus(status)
                    .withBody(body)));
  }
}