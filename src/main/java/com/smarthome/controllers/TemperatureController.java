package com.smarthome.controllers;

import com.smarthome.models.Device;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Controller for temperature control devices
 */
public class TemperatureController extends DeviceController {
    
    /**
     * Get all temperature controllers
     * 
     * @return List of temperature controllers
     */
    public List<com.smarthome.models.TemperatureController> getTemperatureControllers() {
        return devices.stream()
                .filter(device -> device instanceof com.smarthome.models.TemperatureController)
                .map(device -> (com.smarthome.models.TemperatureController) device)
                .collect(Collectors.toList());
    }
    
    /**
     * Set target temperature for a controller
     * 
     * @param deviceId Device ID
     * @param temperature Target temperature
     * @return true if successful
     */
    public boolean setTargetTemperature(String deviceId, double temperature) {
        Device device = getDevice(deviceId);
        if (device instanceof com.smarthome.models.TemperatureController) {
            com.smarthome.models.TemperatureController tempController = (com.smarthome.models.TemperatureController) device;
            return tempController.setTargetTemp(temperature);
        }
        return false;
    }
    
    /**
     * Set mode for a controller
     * 
     * @param deviceId Device ID
     * @param mode Mode (AUTO, HEAT, COOL)
     * @return true if successful
     */
    public boolean setMode(String deviceId, String mode) {
        Device device = getDevice(deviceId);
        if (device instanceof com.smarthome.models.TemperatureController) {
            com.smarthome.models.TemperatureController tempController = (com.smarthome.models.TemperatureController) device;
            return tempController.setMode(mode);
        }
        return false;
    }
    
    /**
     * Update current temperature (simulated sensor reading)
     * 
     * @param deviceId Device ID
     * @param temperature Current temperature
     */
    public void updateCurrentTemperature(String deviceId, double temperature) {
        Device device = getDevice(deviceId);
        if (device instanceof com.smarthome.models.TemperatureController) {
            com.smarthome.models.TemperatureController tempController = (com.smarthome.models.TemperatureController) device;
            tempController.updateCurrentTemp(temperature);
        }
    }
}

