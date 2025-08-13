package com.pandemic.cucumber.setup;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class ConfigFileReader {

    public Properties properties;
    public final String propertyFilePath = System.getProperty("user.dir") +
            "/src/test/java/com/pandemic/cucumber/configs/Configuration.properties";

    public ConfigFileReader() {
        try (BufferedReader reader = new BufferedReader(new FileReader(propertyFilePath))) {
            properties = new Properties();
            properties.load(reader);
        } catch (IOException e) {
            System.out.println("Failed to load configuration: " + e.getMessage());
        }
    }

    public String getBrowserName() {
        return properties.getProperty("browser", "");
    }

    public String getVirusUrl() {
        return properties.getProperty("virusUrl", "");
    }
    
    public String getDistrictUrl() {
        return properties.getProperty("districtUrl", "");
    }
}
