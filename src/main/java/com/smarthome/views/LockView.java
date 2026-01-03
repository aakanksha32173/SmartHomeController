package com.smarthome.views;

import com.smarthome.facade.SmartHomeFacade;
import com.smarthome.models.Device;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Map;

/**
 * View for managing locks and doors
 */
public class LockView extends JPanel {
    private SmartHomeFacade facade;
    private JList<String> deviceList;
    private DefaultListModel<String> listModel;
    private JTextArea statusArea;
    private JButton lockBtn, unlockBtn, openBtn, closeBtn, changePasscodeBtn;
    private JTextField deviceIdField, nameField, locationField, passcodeField;
    private JComboBox<String> deviceTypeCombo;
    private JPasswordField unlockPasscodeField, oldPasscodeField, newPasscodeField;
    
    public LockView(SmartHomeFacade facade) {
        this.facade = facade;
        initializeUI();
    }
    
    private void initializeUI() {
        setLayout(new BorderLayout());
        
        // Left panel - Device list
        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setBorder(BorderFactory.createTitledBorder("Locks & Doors"));
        
        listModel = new DefaultListModel<>();
        deviceList = new JList<>(listModel);
        deviceList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        deviceList.addListSelectionListener(e -> updateStatusDisplay());
        
        JScrollPane listScroll = new JScrollPane(deviceList);
        leftPanel.add(listScroll, BorderLayout.CENTER);
        
        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.addActionListener(e -> refresh());
        leftPanel.add(refreshBtn, BorderLayout.SOUTH);
        
        // Right panel - Controls
        JPanel rightPanel = new JPanel(new BorderLayout());
        
        // Status display
        statusArea = new JTextArea(10, 30);
        statusArea.setEditable(false);
        statusArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        JScrollPane statusScroll = new JScrollPane(statusArea);
        rightPanel.add(statusScroll, BorderLayout.NORTH);
        
        // Control panel
        JPanel controlPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;
        
        // Smart Lock controls
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 1;
        controlPanel.add(new JLabel("Unlock Passcode:"), gbc);
        gbc.gridx = 1;
        unlockPasscodeField = new JPasswordField(15);
        controlPanel.add(unlockPasscodeField, gbc);
        
        unlockBtn = new JButton("Unlock");
        unlockBtn.addActionListener(e -> {
            String selected = deviceList.getSelectedValue();
            if (selected != null) {
                String deviceId = selected.split(" - ")[0];
                String passcode = new String(unlockPasscodeField.getPassword());
                if (facade.unlockSmartLock(deviceId, passcode)) {
                    JOptionPane.showMessageDialog(this, "Lock unlocked!");
                    unlockPasscodeField.setText("");
                    refresh();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to unlock! Check passcode or lock status.");
                }
            }
        });
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2;
        controlPanel.add(unlockBtn, gbc);
        
        lockBtn = new JButton("Lock");
        lockBtn.addActionListener(e -> {
            String selected = deviceList.getSelectedValue();
            if (selected != null) {
                String deviceId = selected.split(" - ")[0];
                if (facade.lockSmartLock(deviceId)) {
                    JOptionPane.showMessageDialog(this, "Lock locked!");
                    refresh();
                }
            }
        });
        gbc.gridy = 2;
        controlPanel.add(lockBtn, gbc);
        
        // Change passcode
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 1;
        controlPanel.add(new JLabel("Old Passcode:"), gbc);
        gbc.gridx = 1;
        oldPasscodeField = new JPasswordField(15);
        controlPanel.add(oldPasscodeField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 4;
        controlPanel.add(new JLabel("New Passcode:"), gbc);
        gbc.gridx = 1;
        newPasscodeField = new JPasswordField(15);
        controlPanel.add(newPasscodeField, gbc);
        
        changePasscodeBtn = new JButton("Change Passcode");
        changePasscodeBtn.addActionListener(e -> {
            String selected = deviceList.getSelectedValue();
            if (selected != null) {
                String deviceId = selected.split(" - ")[0];
                String oldPass = new String(oldPasscodeField.getPassword());
                String newPass = new String(newPasscodeField.getPassword());
                if (facade.changeLockPasscode(deviceId, oldPass, newPass)) {
                    JOptionPane.showMessageDialog(this, "Passcode changed!");
                    oldPasscodeField.setText("");
                    newPasscodeField.setText("");
                    refresh();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to change passcode!");
                }
            }
        });
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        controlPanel.add(changePasscodeBtn, gbc);
        
        // Normal door controls
        openBtn = new JButton("Open Door");
        openBtn.addActionListener(e -> {
            String selected = deviceList.getSelectedValue();
            if (selected != null) {
                String deviceId = selected.split(" - ")[0];
                if (facade.openDoor(deviceId)) {
                    JOptionPane.showMessageDialog(this, "Door opened!");
                    refresh();
                }
            }
        });
        gbc.gridy = 6;
        controlPanel.add(openBtn, gbc);
        
        closeBtn = new JButton("Close Door");
        closeBtn.addActionListener(e -> {
            String selected = deviceList.getSelectedValue();
            if (selected != null) {
                String deviceId = selected.split(" - ")[0];
                if (facade.closeDoor(deviceId)) {
                    JOptionPane.showMessageDialog(this, "Door closed!");
                    refresh();
                }
            }
        });
        gbc.gridy = 7;
        controlPanel.add(closeBtn, gbc);
        
        // Add new device panel
        JPanel addPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc2 = new GridBagConstraints();
        gbc2.insets = new Insets(5, 5, 5, 5);
        gbc2.anchor = GridBagConstraints.WEST;
        
        addPanel.setBorder(BorderFactory.createTitledBorder("Add New Lock/Door"));
        
        gbc2.gridx = 0; gbc2.gridy = 0;
        addPanel.add(new JLabel("Device ID:"), gbc2);
        gbc2.gridx = 1;
        deviceIdField = new JTextField(15);
        addPanel.add(deviceIdField, gbc2);
        
        gbc2.gridx = 0; gbc2.gridy = 1;
        addPanel.add(new JLabel("Name:"), gbc2);
        gbc2.gridx = 1;
        nameField = new JTextField(15);
        addPanel.add(nameField, gbc2);
        
        gbc2.gridx = 0; gbc2.gridy = 2;
        addPanel.add(new JLabel("Location:"), gbc2);
        gbc2.gridx = 1;
        locationField = new JTextField(15);
        addPanel.add(locationField, gbc2);
        
        gbc2.gridx = 0; gbc2.gridy = 3;
        addPanel.add(new JLabel("Type:"), gbc2);
        gbc2.gridx = 1;
        deviceTypeCombo = new JComboBox<>(new String[]{"Smart Lock", "Normal Door"});
        deviceTypeCombo.addActionListener(e -> {
            boolean isLock = deviceTypeCombo.getSelectedItem().equals("Smart Lock");
            passcodeField.setEnabled(isLock);
        });
        addPanel.add(deviceTypeCombo, gbc2);
        
        gbc2.gridx = 0; gbc2.gridy = 4;
        addPanel.add(new JLabel("Passcode (Lock only):"), gbc2);
        gbc2.gridx = 1;
        passcodeField = new JTextField(15);
        passcodeField.setEnabled(true);
        addPanel.add(passcodeField, gbc2);
        
        JButton addBtn = new JButton("Add Device");
        addBtn.addActionListener(e -> {
            String id = deviceIdField.getText();
            String name = nameField.getText();
            String location = locationField.getText();
            String type = (String) deviceTypeCombo.getSelectedItem();
            
            if (id.isEmpty() || name.isEmpty() || location.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!");
                return;
            }
            
            if (type.equals("Smart Lock")) {
                String passcode = passcodeField.getText().isEmpty() ? "0000" : passcodeField.getText();
                facade.addSmartLock(id, name, location, passcode);
            } else {
                facade.addNormalDoor(id, name, location);
            }
            
            deviceIdField.setText("");
            nameField.setText("");
            locationField.setText("");
            passcodeField.setText("");
            refresh();
            JOptionPane.showMessageDialog(this, "Device added!");
        });
        gbc2.gridx = 0; gbc2.gridy = 5; gbc2.gridwidth = 2;
        addPanel.add(addBtn, gbc2);
        
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(controlPanel, BorderLayout.NORTH);
        bottomPanel.add(addPanel, BorderLayout.CENTER);
        
        rightPanel.add(bottomPanel, BorderLayout.CENTER);
        
        // Add panels
        add(leftPanel, BorderLayout.WEST);
        add(rightPanel, BorderLayout.CENTER);
        
        refresh();
    }
    
    private void updateStatusDisplay() {
        String selected = deviceList.getSelectedValue();
        if (selected != null) {
            String deviceId = selected.split(" - ")[0];
            Map<String, Object> status = facade.getDeviceStatus(deviceId);
            if (status != null) {
                StringBuilder sb = new StringBuilder();
                for (Map.Entry<String, Object> entry : status.entrySet()) {
                    sb.append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
                }
                statusArea.setText(sb.toString());
            }
        }
    }
    
    public void refresh() {
        listModel.clear();
        List<Device> devices = facade.getAllLocksAndDoors();
        for (Device device : devices) {
            String display = device.getDeviceId() + " - " + device.getName() + " (" + device.getLocation() + ")";
            listModel.addElement(display);
        }
    }
}

