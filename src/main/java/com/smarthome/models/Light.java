package com.smarthome.models;

import java.util.HashMap;
import java.util.Map;

/**
 * Abstract base class for all light devices
 */
public abstract class Light extends Device {
    protected int brightness; // 0-100
    
    /**
     * Initialize a light device
     * 
     * @param deviceId Unique identifier
     * @param name Device name
     * @param location Device location
     * @param brightness Initial brightness level (0-100)
     */
    public Light(String deviceId, String name, String location, int brightness) {
        super(deviceId, name, location);
        this.brightness = Math.max(0, Math.min(100, brightness));
        this.state = DeviceState.OFF;
    }
    
    public int getBrightness() {
        return brightness;
    }
    
    @Override
    public boolean turnOn() {
        if (state == DeviceState.OFF) {
            state = DeviceState.ON;
            if (brightness == 0) {
                brightness = 50; // Default brightness
            }
            return true;
        }
        return false;
    }
    
    @Override
    public boolean turnOff() {
        if (state == DeviceState.ON) {
            state = DeviceState.OFF;
            brightness = 0;
            return true;
        }
        return false;
    }
    
    /**
     * Set brightness level
     * 
     * @param level Brightness level (0-100)
     * @return true if successful
     */
    public boolean setBrightness(int level) {
        if (state == DeviceState.ON) {
            brightness = Math.max(0, Math.min(100, level));
            return true;
        }
        return false;
    }
    
    /**
     * Get the type of light
     * 
     * @return Light type as string
     */
    public abstract String getLightType();
    
    @Override
    public Map<String, Object> getStatus() {
        Map<String, Object> status = new HashMap<>();
        status.put("deviceId", deviceId);
        status.put("name", name);
        status.put("location", location);
        status.put("type", getLightType());
        status.put("state", state.toString());
        status.put("brightness", brightness);
        return status;
    }
}

