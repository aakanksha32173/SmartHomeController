package com.smarthome.controllers;

import com.smarthome.models.Device;
import com.smarthome.models.Light;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Controller for light devices
 */
public class LightController extends DeviceController {
    
    /**
     * Get all light devices
     * 
     * @return List of light devices
     */
    public List<Light> getLights() {
        return devices.stream()
                .filter(device -> device instanceof Light)
                .map(device -> (Light) device)
                .collect(Collectors.toList());
    }
    
    /**
     * Set brightness for a light
     * 
     * @param deviceId Device ID
     * @param brightness Brightness level (0-100)
     * @return true if successful
     */
    public boolean setBrightness(String deviceId, int brightness) {
        Device device = getDevice(deviceId);
        if (device instanceof Light) {
            Light light = (Light) device;
            return light.setBrightness(brightness);
        }
        return false;
    }
    
    /**
     * Turn on all lights
     * 
     * @return Number of lights turned on
     */
    public int turnOnAllLights() {
        int count = 0;
        for (Light light : getLights()) {
            if (light.turnOn()) {
                count++;
            }
        }
        return count;
    }
    
    /**
     * Turn off all lights
     * 
     * @return Number of lights turned off
     */
    public int turnOffAllLights() {
        int count = 0;
        for (Light light : getLights()) {
            if (light.turnOff()) {
                count++;
            }
        }
        return count;
    }
}

