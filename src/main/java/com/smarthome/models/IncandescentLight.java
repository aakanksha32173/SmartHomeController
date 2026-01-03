package com.smarthome.models;

import java.util.Map;

/**
 * Incandescent Light implementation
 */
public class IncandescentLight extends Light {
    private int wattage;
    
    /**
     * Initialize incandescent light
     * 
     * @param deviceId Unique identifier
     * @param name Device name
     * @param location Device location
     * @param brightness Initial brightness (0-100)
     * @param wattage Bulb wattage
     */
    public IncandescentLight(String deviceId, String name, String location, int brightness, int wattage) {
        super(deviceId, name, location, brightness);
        this.wattage = wattage;
    }
    
    public IncandescentLight(String deviceId, String name, String location) {
        this(deviceId, name, location, 0, 60);
    }
    
    public int getWattage() {
        return wattage;
    }
    
    @Override
    public String getLightType() {
        return "Incandescent";
    }
    
    @Override
    public Map<String, Object> getStatus() {
        Map<String, Object> status = super.getStatus();
        status.put("wattage", wattage);
        return status;
    }
}

