package com.balwantsingh.automation.core;

import java.io.InputStream;
import java.util.Properties;

public class ConfigManager {
	private static final Properties props = new Properties();

	static {
		try (InputStream is = ConfigManager.class.getClassLoader().getResourceAsStream("config.properties")) {
			if (is != null)
				props.load(is);
			else
				throw new RuntimeException("config.properties not found");
		} catch (Exception e) {
			throw new RuntimeException("Failed to load config", e);
		}
	}

	public static String get(String key) {
		return props.getProperty(key);
	}

	public static int getInt(String key) {
		return Integer.parseInt(props.getProperty(key));
	}

	public static boolean getBool(String key) {
		return Boolean.parseBoolean(props.getProperty(key));
	}
}