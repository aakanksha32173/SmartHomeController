package com.smarthome.facade;

import com.smarthome.controllers.LightController;
import com.smarthome.controllers.TemperatureController;
import com.smarthome.controllers.LockController;
import com.smarthome.models.Device;
import com.smarthome.models.LEDLight;
import com.smarthome.models.IncandescentLight;
import com.smarthome.models.SmartLock;
import com.smarthome.models.NormalDoor;
import java.util.List;
import java.util.Map;

/**
 * Facade pattern implementation
 * Provides a unified interface to the smart home system
 * Simplifies interactions with multiple subsystems
 */
public class SmartHomeFacade {
    private LightController lightController;
    private TemperatureController tempController;
    private LockController lockController;
    
    public SmartHomeFacade() {
        this.lightController = new LightController();
        this.tempController = new TemperatureController();
        this.lockController = new LockController();
    }
    
    // ========== Light Operations ==========
    
    /**
     * Add an LED light
     */
    public void addLEDLight(String deviceId, String name, String location, int brightness, int colorTemp) {
        LEDLight light = new LEDLight(deviceId, name, location, brightness, colorTemp);
        lightController.addDevice(light);
    }
    
    /**
     * Add an incandescent light
     */
    public void addIncandescentLight(String deviceId, String name, String location, int brightness, int wattage) {
        IncandescentLight light = new IncandescentLight(deviceId, name, location, brightness, wattage);
        lightController.addDevice(light);
    }
    
    /**
     * Turn on a light
     */
    public boolean turnOnLight(String deviceId) {
        return lightController.turnOnDevice(deviceId);
    }
    
    /**
     * Turn off a light
     */
    public boolean turnOffLight(String deviceId) {
        return lightController.turnOffDevice(deviceId);
    }
    
    /**
     * Set brightness for a light
     */
    public boolean setLightBrightness(String deviceId, int brightness) {
        return lightController.setBrightness(deviceId, brightness);
    }
    
    /**
     * Turn on all lights
     */
    public int turnOnAllLights() {
        return lightController.turnOnAllLights();
    }
    
    /**
     * Turn off all lights
     */
    public int turnOffAllLights() {
        return lightController.turnOffAllLights();
    }
    
    /**
     * Get all lights
     */
    public List<Device> getAllLights() {
        return lightController.getAllDevices();
    }
    
    // ========== Temperature Operations ==========
    
    /**
     * Add a temperature controller
     */
    public void addTemperatureController(String deviceId, String name, String location, 
                                        double currentTemp, double targetTemp) {
        com.smarthome.models.TemperatureController controller = 
            new com.smarthome.models.TemperatureController(deviceId, name, location, currentTemp, targetTemp);
        tempController.addDevice(controller);
    }
    
    /**
     * Turn on temperature controller
     */
    public boolean turnOnTemperatureController(String deviceId) {
        return tempController.turnOnDevice(deviceId);
    }
    
    /**
     * Turn off temperature controller
     */
    public boolean turnOffTemperatureController(String deviceId) {
        return tempController.turnOffDevice(deviceId);
    }
    
    /**
     * Set target temperature
     */
    public boolean setTargetTemperature(String deviceId, double temperature) {
        return tempController.setTargetTemperature(deviceId, temperature);
    }
    
    /**
     * Set mode (AUTO, HEAT, COOL)
     */
    public boolean setTemperatureMode(String deviceId, String mode) {
        return tempController.setMode(deviceId, mode);
    }
    
    /**
     * Update current temperature (simulated sensor)
     */
    public void updateCurrentTemperature(String deviceId, double temperature) {
        tempController.updateCurrentTemperature(deviceId, temperature);
    }
    
    /**
     * Get all temperature controllers
     */
    public List<Device> getAllTemperatureControllers() {
        return tempController.getAllDevices();
    }
    
    // ========== Lock and Door Operations ==========
    
    /**
     * Add a smart lock
     */
    public void addSmartLock(String deviceId, String name, String location, String passcode) {
        SmartLock lock = new SmartLock(deviceId, name, location, passcode);
        lockController.addDevice(lock);
    }
    
    /**
     * Add a normal door
     */
    public void addNormalDoor(String deviceId, String name, String location) {
        NormalDoor door = new NormalDoor(deviceId, name, location);
        lockController.addDevice(door);
    }
    
    /**
     * Unlock smart lock with passcode
     */
    public boolean unlockSmartLock(String deviceId, String passcode) {
        return lockController.unlockSmartLock(deviceId, passcode);
    }
    
    /**
     * Lock smart lock
     */
    public boolean lockSmartLock(String deviceId) {
        return lockController.lockSmartLock(deviceId);
    }
    
    /**
     * Change passcode for smart lock
     */
    public boolean changeLockPasscode(String deviceId, String oldPasscode, String newPasscode) {
        return lockController.changePasscode(deviceId, oldPasscode, newPasscode);
    }
    
    /**
     * Open normal door
     */
    public boolean openDoor(String deviceId) {
        return lockController.openDoor(deviceId);
    }
    
    /**
     * Close normal door
     */
    public boolean closeDoor(String deviceId) {
        return lockController.closeDoor(deviceId);
    }
    
    /**
     * Get all locks and doors
     */
    public List<Device> getAllLocksAndDoors() {
        return lockController.getAllDevices();
    }
    
    // ========== Unified Operations ==========
    
    /**
     * Get all devices in the system
     */
    public List<Device> getAllDevices() {
        List<Device> allDevices = new java.util.ArrayList<>();
        allDevices.addAll(lightController.getAllDevices());
        allDevices.addAll(tempController.getAllDevices());
        allDevices.addAll(lockController.getAllDevices());
        return allDevices;
    }
    
    /**
     * Get device status
     */
    public Map<String, Object> getDeviceStatus(String deviceId) {
        Device device = lightController.getDevice(deviceId);
        if (device != null) {
            return device.getStatus();
        }
        
        device = tempController.getDevice(deviceId);
        if (device != null) {
            return device.getStatus();
        }
        
        device = lockController.getDevice(deviceId);
        if (device != null) {
            return device.getStatus();
        }
        
        return new java.util.HashMap<>();
    }
    
    /**
     * Turn off all devices (home away mode)
     */
    public void turnOffAllDevices() {
        turnOffAllLights();
        for (Device device : tempController.getAllDevices()) {
            device.turnOff();
        }
    }
}

