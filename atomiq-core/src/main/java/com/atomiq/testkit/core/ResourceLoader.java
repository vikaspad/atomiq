package com.atomiq.testkit.core;

import java.io.InputStream;

public final class ResourceLoader {
  public static InputStream resource(String path) {
    var cl = Thread.currentThread().getContextClassLoader();
    var in = cl.getResourceAsStream(path);
    if (in == null) throw new IllegalArgumentException("Resource not found: " + path);
    return in;
  }
}
