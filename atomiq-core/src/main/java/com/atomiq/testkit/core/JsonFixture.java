package com.atomiq.testkit.core;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public final class JsonFixture {
  private static final ObjectMapper MAPPER = new ObjectMapper();

  public static String loadText(String path) {
    try (InputStream in = ResourceLoader.resource(path)) {
      return new String(in.readAllBytes(), StandardCharsets.UTF_8);
    } catch (Exception e) { throw new IllegalStateException("Cannot load fixture: " + path, e); }
  }

  public static JsonNode load(String path) {
    try { return MAPPER.readTree(loadText(path)); }
    catch (Exception e) { throw new IllegalStateException(e); }
  }
}
