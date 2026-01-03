package com.smarthome.models;

import java.util.HashMap;
import java.util.Map;

/**
 * Normal door without smart features
 */
public class NormalDoor extends Device {
    
    /**
     * Initialize normal door
     * 
     * @param deviceId Unique identifier
     * @param name Device name
     * @param location Device location
     */
    public NormalDoor(String deviceId, String name, String location) {
        super(deviceId, name, location);
        this.state = DeviceState.CLOSED;
    }
    
    public boolean isOpen() {
        return state == DeviceState.OPEN;
    }
    
    @Override
    public boolean turnOn() {
        return open();
    }
    
    @Override
    public boolean turnOff() {
        return close();
    }
    
    /**
     * Open the door
     * 
     * @return true if successful
     */
    public boolean open() {
        if (state == DeviceState.CLOSED) {
            state = DeviceState.OPEN;
            return true;
        }
        return false;
    }
    
    /**
     * Close the door
     * 
     * @return true if successful
     */
    public boolean close() {
        if (state == DeviceState.OPEN) {
            state = DeviceState.CLOSED;
            return true;
        }
        return false;
    }
    
    @Override
    public Map<String, Object> getStatus() {
        Map<String, Object> status = new HashMap<>();
        status.put("deviceId", deviceId);
        status.put("name", name);
        status.put("location", location);
        status.put("type", "Normal Door");
        status.put("state", state.toString());
        return status;
    }
}

