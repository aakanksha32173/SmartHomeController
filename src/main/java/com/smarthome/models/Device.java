package com.smarthome.models;

import java.util.Map;

/**
 * Abstract base class for all smart home devices
 * Follows the Template Method pattern
 */
public abstract class Device {
    protected String deviceId;
    protected String name;
    protected String location;
    protected DeviceState state;
    
    /**
     * Initialize a device
     * 
     * @param deviceId Unique identifier for the device
     * @param name Human-readable name of the device
     * @param location Location of the device in the home
     */
    public Device(String deviceId, String name, String location) {
        this.deviceId = deviceId;
        this.name = name;
        this.location = location;
        this.state = DeviceState.OFF;
    }
    
    public String getDeviceId() {
        return deviceId;
    }
    
    public String getName() {
        return name;
    }
    
    public String getLocation() {
        return location;
    }
    
    public DeviceState getState() {
        return state;
    }
    
    /**
     * Turn on the device
     * 
     * @return true if successful, false otherwise
     */
    public abstract boolean turnOn();
    
    /**
     * Turn off the device
     * 
     * @return true if successful, false otherwise
     */
    public abstract boolean turnOff();
    
    /**
     * Get current status of the device
     * 
     * @return Map containing device status information
     */
    public abstract Map<String, Object> getStatus();
    
    @Override
    public String toString() {
        return name + " (" + deviceId + ") at " + location + " - State: " + state;
    }
}

