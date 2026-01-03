package com.smarthome.models;

import java.util.Map;

/**
 * LED Light implementation
 */
public class LEDLight extends Light {
    private int colorTemp; // Color temperature in Kelvin (2000-6500)
    
    /**
     * Initialize LED light
     * 
     * @param deviceId Unique identifier
     * @param name Device name
     * @param location Device location
     * @param brightness Initial brightness (0-100)
     * @param colorTemp Color temperature in Kelvin (2000-6500)
     */
    public LEDLight(String deviceId, String name, String location, int brightness, int colorTemp) {
        super(deviceId, name, location, brightness);
        this.colorTemp = Math.max(2000, Math.min(6500, colorTemp));
    }
    
    public LEDLight(String deviceId, String name, String location) {
        this(deviceId, name, location, 0, 3000);
    }
    
    public int getColorTemp() {
        return colorTemp;
    }
    
    /**
     * Set color temperature
     * 
     * @param temp Color temperature in Kelvin (2000-6500)
     * @return true if successful
     */
    public boolean setColorTemp(int temp) {
        if (state == DeviceState.ON) {
            colorTemp = Math.max(2000, Math.min(6500, temp));
            return true;
        }
        return false;
    }
    
    @Override
    public String getLightType() {
        return "LED";
    }
    
    @Override
    public Map<String, Object> getStatus() {
        Map<String, Object> status = super.getStatus();
        status.put("colorTemperature", colorTemp);
        return status;
    }
}

