package com.smarthome.models;

import java.util.HashMap;
import java.util.Map;

/**
 * Smart lock with passcode authentication
 */
public class SmartLock extends Device {
    private String passcode;
    private int failedAttempts;
    private static final int MAX_ATTEMPTS = 3;
    private boolean lockedOut;
    
    /**
     * Initialize smart lock
     * 
     * @param deviceId Unique identifier
     * @param name Device name
     * @param location Device location
     * @param passcode Initial passcode (default: "0000")
     */
    public SmartLock(String deviceId, String name, String location, String passcode) {
        super(deviceId, name, location);
        this.passcode = passcode;
        this.state = DeviceState.LOCKED;
        this.failedAttempts = 0;
        this.lockedOut = false;
    }
    
    public SmartLock(String deviceId, String name, String location) {
        this(deviceId, name, location, "0000");
    }
    
    public boolean isLocked() {
        return state == DeviceState.LOCKED;
    }
    
    public boolean isLockedOut() {
        return lockedOut;
    }
    
    @Override
    public boolean turnOn() {
        return unlock("");
    }
    
    @Override
    public boolean turnOff() {
        return lock();
    }
    
    /**
     * Lock the door
     * 
     * @return true if successful
     */
    public boolean lock() {
        if (state == DeviceState.UNLOCKED) {
            state = DeviceState.LOCKED;
            failedAttempts = 0; // Reset failed attempts on successful lock
            return true;
        }
        return false;
    }
    
    /**
     * Unlock the door with passcode
     * 
     * @param enteredPasscode Passcode entered by user
     * @return true if successful, false otherwise
     */
    public boolean unlock(String enteredPasscode) {
        if (lockedOut) {
            return false;
        }
        
        if (enteredPasscode.equals(passcode)) {
            if (state == DeviceState.LOCKED) {
                state = DeviceState.UNLOCKED;
                failedAttempts = 0;
                return true;
            }
        } else {
            failedAttempts++;
            if (failedAttempts >= MAX_ATTEMPTS) {
                lockedOut = true;
            }
        }
        return false;
    }
    
    /**
     * Change the passcode
     * 
     * @param oldPasscode Current passcode
     * @param newPasscode New passcode
     * @return true if successful
     */
    public boolean changePasscode(String oldPasscode, String newPasscode) {
        if (oldPasscode.equals(passcode)) {
            passcode = newPasscode;
            failedAttempts = 0;
            lockedOut = false;
            return true;
        }
        return false;
    }
    
    /**
     * Reset lockout status (admin function)
     */
    public void resetLockout() {
        lockedOut = false;
        failedAttempts = 0;
    }
    
    public int getFailedAttempts() {
        return failedAttempts;
    }
    
    @Override
    public Map<String, Object> getStatus() {
        Map<String, Object> status = new HashMap<>();
        status.put("deviceId", deviceId);
        status.put("name", name);
        status.put("location", location);
        status.put("type", "Smart Lock");
        status.put("state", state.toString());
        status.put("lockedOut", lockedOut);
        status.put("failedAttempts", failedAttempts);
        return status;
    }
}

