package com.smarthome.controllers;

import com.smarthome.models.Device;
import com.smarthome.models.SmartLock;
import com.smarthome.models.NormalDoor;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Controller for lock and door devices
 */
public class LockController extends DeviceController {
    
    /**
     * Get all smart locks
     * 
     * @return List of smart locks
     */
    public List<SmartLock> getSmartLocks() {
        return devices.stream()
                .filter(device -> device instanceof SmartLock)
                .map(device -> (SmartLock) device)
                .collect(Collectors.toList());
    }
    
    /**
     * Get all normal doors
     * 
     * @return List of normal doors
     */
    public List<NormalDoor> getNormalDoors() {
        return devices.stream()
                .filter(device -> device instanceof NormalDoor)
                .map(device -> (NormalDoor) device)
                .collect(Collectors.toList());
    }
    
    /**
     * Unlock a smart lock with passcode
     * 
     * @param deviceId Device ID
     * @param passcode Passcode
     * @return true if successful
     */
    public boolean unlockSmartLock(String deviceId, String passcode) {
        Device device = getDevice(deviceId);
        if (device instanceof SmartLock) {
            SmartLock lock = (SmartLock) device;
            return lock.unlock(passcode);
        }
        return false;
    }
    
    /**
     * Lock a smart lock
     * 
     * @param deviceId Device ID
     * @return true if successful
     */
    public boolean lockSmartLock(String deviceId) {
        Device device = getDevice(deviceId);
        if (device instanceof SmartLock) {
            SmartLock lock = (SmartLock) device;
            return lock.lock();
        }
        return false;
    }
    
    /**
     * Change passcode for a smart lock
     * 
     * @param deviceId Device ID
     * @param oldPasscode Old passcode
     * @param newPasscode New passcode
     * @return true if successful
     */
    public boolean changePasscode(String deviceId, String oldPasscode, String newPasscode) {
        Device device = getDevice(deviceId);
        if (device instanceof SmartLock) {
            SmartLock lock = (SmartLock) device;
            return lock.changePasscode(oldPasscode, newPasscode);
        }
        return false;
    }
    
    /**
     * Open a normal door
     * 
     * @param deviceId Device ID
     * @return true if successful
     */
    public boolean openDoor(String deviceId) {
        Device device = getDevice(deviceId);
        if (device instanceof NormalDoor) {
            NormalDoor door = (NormalDoor) device;
            return door.open();
        }
        return false;
    }
    
    /**
     * Close a normal door
     * 
     * @param deviceId Device ID
     * @return true if successful
     */
    public boolean closeDoor(String deviceId) {
        Device device = getDevice(deviceId);
        if (device instanceof NormalDoor) {
            NormalDoor door = (NormalDoor) device;
            return door.close();
        }
        return false;
    }
}

