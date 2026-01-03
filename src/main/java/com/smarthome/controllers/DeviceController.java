package com.smarthome.controllers;

import com.smarthome.models.Device;
import java.util.List;
import java.util.ArrayList;

/**
 * Base controller for device management
 */
public class DeviceController {
    protected List<Device> devices;
    
    public DeviceController() {
        this.devices = new ArrayList<>();
    }
    
    /**
     * Add a device to the controller
     * 
     * @param device Device to add
     */
    public void addDevice(Device device) {
        devices.add(device);
    }
    
    /**
     * Remove a device from the controller
     * 
     * @param deviceId Device ID to remove
     * @return true if device was found and removed
     */
    public boolean removeDevice(String deviceId) {
        return devices.removeIf(device -> device.getDeviceId().equals(deviceId));
    }
    
    /**
     * Get device by ID
     * 
     * @param deviceId Device ID
     * @return Device if found, null otherwise
     */
    public Device getDevice(String deviceId) {
        return devices.stream()
                .filter(device -> device.getDeviceId().equals(deviceId))
                .findFirst()
                .orElse(null);
    }
    
    /**
     * Get all devices
     * 
     * @return List of all devices
     */
    public List<Device> getAllDevices() {
        return new ArrayList<>(devices);
    }
    
    /**
     * Turn on a device
     * 
     * @param deviceId Device ID
     * @return true if successful
     */
    public boolean turnOnDevice(String deviceId) {
        Device device = getDevice(deviceId);
        return device != null && device.turnOn();
    }
    
    /**
     * Turn off a device
     * 
     * @param deviceId Device ID
     * @return true if successful
     */
    public boolean turnOffDevice(String deviceId) {
        Device device = getDevice(deviceId);
        return device != null && device.turnOff();
    }
}

