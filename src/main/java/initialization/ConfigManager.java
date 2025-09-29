package initialization;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigManager {

	private static Properties properties;

	private static final String CONFIG_FILE="src\\main\\resources\\config.properties";

	static {

		properties = new Properties();

		try {

			FileInputStream input = new FileInputStream(CONFIG_FILE);

			properties.load(input);

			input.close();

		}catch(Exception e) {

			throw new RuntimeException("Failed to read config properties file");

		}

	}



	public static String getProperty(String key) {

		return properties.getProperty(key);

	}

	public static String getBaseUrl() {

		return properties.getProperty("base_Url");

	}

	public static String getbrowser() {

		return properties.getProperty("browser");

	}

	public static String getTimeout() {

		return properties.getProperty("timeout");

	}

	public static String getImplicitwait () {

		return properties.getProperty("implicit.wait");

	}

	public static String getExplicitwait () {

		return properties.getProperty("explicitwait");

	}



}