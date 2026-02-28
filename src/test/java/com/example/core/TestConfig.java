package com.example.core;

import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
import java.util.Properties;

public final class TestConfig {
  private static final Properties PROPS = load();

  private TestConfig() {}

  public static String browser() {
    return get("browser", "chrome").toLowerCase(Locale.ROOT);
  }

  public static boolean headless() {
    return Boolean.parseBoolean(get("headless", "true"));
  }

  private static String get(String key, String defaultValue) {
    String sys = System.getProperty(key);
    if (sys != null && !sys.isBlank()) {
      return sys.trim();
    }
    String fromFile = PROPS.getProperty(key);
    if (fromFile != null && !fromFile.isBlank()) {
      return fromFile.trim();
    }
    return defaultValue;
  }

  private static Properties load() {
    Properties p = new Properties();
    try (InputStream is = TestConfig.class.getClassLoader().getResourceAsStream("config.properties")) {
      if (is != null) {
        p.load(is);
      }
    } catch (IOException e) {
      throw new RuntimeException("Failed to load config.properties", e);
    }
    return p;
  }
}

