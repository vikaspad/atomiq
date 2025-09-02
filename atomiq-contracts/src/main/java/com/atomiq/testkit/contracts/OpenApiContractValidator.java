package com.atomiq.testkit.contracts;

import org.everit.json.schema.Schema;
import org.everit.json.schema.loader.SchemaLoader;
import org.json.JSONObject;
import org.json.JSONTokener;
import java.io.InputStream;

public final class OpenApiContractValidator {
  public static void assertMatchesSchema(String schemaResource, String json) {
    try (InputStream in = OpenApiContractValidator.class.getClassLoader().getResourceAsStream(schemaResource)) {
      Schema schema = SchemaLoader.load(new JSONObject(new JSONTokener(in)));
      schema.validate(new JSONObject(json));
    } catch (Exception e) { throw new AssertionError("Schema validation failed: " + e.getMessage(), e); }
  }
}
