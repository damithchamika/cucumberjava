package com.Algorial.automation;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;


public class ConfigFileReader {

    private final Properties properties = new Properties();

    public ConfigFileReader() {
        try (InputStream resource = getClass().getClassLoader().getResourceAsStream("Configuration.properties")) {
            if (resource == null) {
                throw new IllegalStateException("Configuration.properties not found on the classpath.");
            }
            properties.load(resource);
        } catch (IOException e) {
            throw new IllegalStateException("Unable to load Configuration.properties.", e);
        }
    }

    public String getDriverPath() {
        String driverPath = properties.getProperty("driverpath");
        if (driverPath != null)
            return driverPath;
        else
            throw new RuntimeException("driverPath not specified in the Configuration.properties file.");
    }

    public long getImplicitlyWait() {
        String implicitlyWait = properties.getProperty("implicitwaittime");
        if (implicitlyWait != null)
            return Long.parseLong(implicitlyWait);
        else
            throw new RuntimeException("implicitlyWait not specified in the Configuration.properties file.");
    }

    public String getApplicationUrl() {
        String url = properties.getProperty("URL");
        if (url != null)
            return url;
        else
            throw new RuntimeException("url not specified in the Configuration.properties file.");
    }

//	public String getApplicationAdminUrl() {
//		String url = properties.getProperty("adminUrl");
//		if (url != null)
//			return url;
//		else
//			throw new RuntimeException("url not specified in the Configuration.properties file.");
//	}

    public String getLoginUsername() {
        String url = properties.getProperty("username");
        if (url != null)
            return url;
        else
            throw new RuntimeException("username not specified in the Configuration.properties file.");
    }

    public String getLoginPassword() {
        String url = properties.getProperty("password");
        if (url != null)
            return url;
        else
            throw new RuntimeException("password not specified in the Configuration.properties file.");
    }

//	public String getApplicationAgentUrl() {
//		String url = properties.getProperty("agentUrl");
//		if (url != null)
//			return url;
//		else
//			throw new RuntimeException("url not specified in the Configuration.properties file.");
//	}
}
