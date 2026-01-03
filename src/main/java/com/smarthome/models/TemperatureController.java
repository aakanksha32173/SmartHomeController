package com.smarthome.models;

import java.util.HashMap;
import java.util.Map;

/**
 * Temperature control device (HVAC system)
 */
public class TemperatureController extends Device {
    private double currentTemp;
    private double targetTemp;
    private String mode; // AUTO, HEAT, COOL
    
    /**
     * Initialize temperature controller
     * 
     * @param deviceId Unique identifier
     * @param name Device name
     * @param location Device location
     * @param currentTemp Current room temperature in Celsius
     * @param targetTemp Target temperature in Celsius
     */
    public TemperatureController(String deviceId, String name, String location, 
                                 double currentTemp, double targetTemp) {
        super(deviceId, name, location);
        this.currentTemp = currentTemp;
        this.targetTemp = targetTemp;
        this.state = DeviceState.OFF;
        this.mode = "AUTO";
    }
    
    public TemperatureController(String deviceId, String name, String location) {
        this(deviceId, name, location, 22.0, 22.0);
    }
    
    public double getCurrentTemp() {
        return currentTemp;
    }
    
    public double getTargetTemp() {
        return targetTemp;
    }
    
    public String getMode() {
        return mode;
    }
    
    @Override
    public boolean turnOn() {
        if (state == DeviceState.OFF) {
            state = DeviceState.ON;
            return true;
        }
        return false;
    }
    
    @Override
    public boolean turnOff() {
        if (state == DeviceState.ON) {
            state = DeviceState.OFF;
            return true;
        }
        return false;
    }
    
    /**
     * Set target temperature
     * 
     * @param temperature Target temperature in Celsius
     * @return true if successful
     */
    public boolean setTargetTemp(double temperature) {
        if (state == DeviceState.ON) {
            targetTemp = temperature;
            return true;
        }
        return false;
    }
    
    /**
     * Set operation mode
     * 
     * @param mode Operation mode (AUTO, HEAT, COOL)
     * @return true if successful
     */
    public boolean setMode(String mode) {
        String upperMode = mode.toUpperCase();
        if (upperMode.equals("AUTO") || upperMode.equals("HEAT") || upperMode.equals("COOL")) {
            this.mode = upperMode;
            return true;
        }
        return false;
    }
    
    /**
     * Update current room temperature (simulated sensor reading)
     * 
     * @param temperature Current temperature in Celsius
     */
    public void updateCurrentTemp(double temperature) {
        this.currentTemp = temperature;
    }
    
    @Override
    public Map<String, Object> getStatus() {
        Map<String, Object> status = new HashMap<>();
        status.put("deviceId", deviceId);
        status.put("name", name);
        status.put("location", location);
        status.put("type", "Temperature Controller");
        status.put("state", state.toString());
        status.put("currentTemperature", currentTemp);
        status.put("targetTemperature", targetTemp);
        status.put("mode", mode);
        return status;
    }
}

