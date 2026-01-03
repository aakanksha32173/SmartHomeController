package com.smarthome.views;

import com.smarthome.facade.SmartHomeFacade;
import com.smarthome.models.Device;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Map;

/**
 * View for managing temperature controllers
 */
public class TemperatureView extends JPanel {
    private SmartHomeFacade facade;
    private JList<String> deviceList;
    private DefaultListModel<String> listModel;
    private JTextArea statusArea;
    private JButton turnOnBtn, turnOffBtn, setTempBtn, setModeBtn;
    private JTextField deviceIdField, nameField, locationField;
    private JSpinner targetTempSpinner;
    private JComboBox<String> modeCombo;
    
    public TemperatureView(SmartHomeFacade facade) {
        this.facade = facade;
        initializeUI();
    }
    
    private void initializeUI() {
        setLayout(new BorderLayout());
        
        // Left panel - Device list
        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setBorder(BorderFactory.createTitledBorder("Temperature Controllers"));
        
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
        
        turnOnBtn = new JButton("Turn On");
        turnOnBtn.addActionListener(e -> {
            String selected = deviceList.getSelectedValue();
            if (selected != null) {
                String deviceId = selected.split(" - ")[0];
                if (facade.turnOnTemperatureController(deviceId)) {
                    JOptionPane.showMessageDialog(this, "Temperature controller turned on!");
                    refresh();
                }
            }
        });
        
        turnOffBtn = new JButton("Turn Off");
        turnOffBtn.addActionListener(e -> {
            String selected = deviceList.getSelectedValue();
            if (selected != null) {
                String deviceId = selected.split(" - ")[0];
                if (facade.turnOffTemperatureController(deviceId)) {
                    JOptionPane.showMessageDialog(this, "Temperature controller turned off!");
                    refresh();
                }
            }
        });
        
        gbc.gridx = 0; gbc.gridy = 0;
        controlPanel.add(turnOnBtn, gbc);
        gbc.gridx = 1;
        controlPanel.add(turnOffBtn, gbc);
        
        // Temperature control
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 1;
        controlPanel.add(new JLabel("Target Temperature (°C):"), gbc);
        gbc.gridx = 1;
        targetTempSpinner = new JSpinner(new SpinnerNumberModel(22.0, 10.0, 35.0, 0.5));
        controlPanel.add(targetTempSpinner, gbc);
        
        setTempBtn = new JButton("Set Target Temperature");
        setTempBtn.addActionListener(e -> {
            String selected = deviceList.getSelectedValue();
            if (selected != null) {
                String deviceId = selected.split(" - ")[0];
                double temp = (Double) targetTempSpinner.getValue();
                if (facade.setTargetTemperature(deviceId, temp)) {
                    JOptionPane.showMessageDialog(this, "Target temperature set to " + temp + "°C");
                    refresh();
                }
            }
        });
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        controlPanel.add(setTempBtn, gbc);
        
        // Mode control
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 1;
        controlPanel.add(new JLabel("Mode:"), gbc);
        gbc.gridx = 1;
        modeCombo = new JComboBox<>(new String[]{"AUTO", "HEAT", "COOL"});
        controlPanel.add(modeCombo, gbc);
        
        setModeBtn = new JButton("Set Mode");
        setModeBtn.addActionListener(e -> {
            String selected = deviceList.getSelectedValue();
            if (selected != null) {
                String deviceId = selected.split(" - ")[0];
                String mode = (String) modeCombo.getSelectedItem();
                if (facade.setTemperatureMode(deviceId, mode)) {
                    JOptionPane.showMessageDialog(this, "Mode set to " + mode);
                    refresh();
                }
            }
        });
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        controlPanel.add(setModeBtn, gbc);
        
        // Add new controller panel
        JPanel addPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc2 = new GridBagConstraints();
        gbc2.insets = new Insets(5, 5, 5, 5);
        gbc2.anchor = GridBagConstraints.WEST;
        
        addPanel.setBorder(BorderFactory.createTitledBorder("Add New Temperature Controller"));
        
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
        
        JButton addBtn = new JButton("Add Controller");
        addBtn.addActionListener(e -> {
            String id = deviceIdField.getText();
            String name = nameField.getText();
            String location = locationField.getText();
            
            if (id.isEmpty() || name.isEmpty() || location.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!");
                return;
            }
            
            facade.addTemperatureController(id, name, location, 22.0, 22.0);
            deviceIdField.setText("");
            nameField.setText("");
            locationField.setText("");
            refresh();
            JOptionPane.showMessageDialog(this, "Temperature controller added!");
        });
        gbc2.gridx = 0; gbc2.gridy = 3; gbc2.gridwidth = 2;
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
        List<Device> controllers = facade.getAllTemperatureControllers();
        for (Device controller : controllers) {
            String display = controller.getDeviceId() + " - " + controller.getName() + " (" + controller.getLocation() + ")";
            listModel.addElement(display);
        }
    }
}

