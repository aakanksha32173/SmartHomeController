package com.smarthome.views;

import com.smarthome.facade.SmartHomeFacade;
import com.smarthome.models.Device;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Map;

/**
 * View for managing lights
 */
public class LightView extends JPanel {
    private SmartHomeFacade facade;
    private JList<String> deviceList;
    private DefaultListModel<String> listModel;
    private JTextArea statusArea;
    private JButton turnOnBtn, turnOffBtn, setBrightnessBtn;
    private JSlider brightnessSlider;
    private JTextField deviceIdField, nameField, locationField;
    private JComboBox<String> lightTypeCombo;
    
    public LightView(SmartHomeFacade facade) {
        this.facade = facade;
        initializeUI();
    }
    
    private void initializeUI() {
        setLayout(new BorderLayout());
        
        // Left panel - Device list
        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setBorder(BorderFactory.createTitledBorder("Lights"));
        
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
                if (facade.turnOnLight(deviceId)) {
                    JOptionPane.showMessageDialog(this, "Light turned on!");
                    refresh();
                }
            }
        });
        
        turnOffBtn = new JButton("Turn Off");
        turnOffBtn.addActionListener(e -> {
            String selected = deviceList.getSelectedValue();
            if (selected != null) {
                String deviceId = selected.split(" - ")[0];
                if (facade.turnOffLight(deviceId)) {
                    JOptionPane.showMessageDialog(this, "Light turned off!");
                    refresh();
                }
            }
        });
        
        gbc.gridx = 0; gbc.gridy = 0;
        controlPanel.add(turnOnBtn, gbc);
        gbc.gridx = 1;
        controlPanel.add(turnOffBtn, gbc);
        
        // Brightness control
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2;
        controlPanel.add(new JLabel("Brightness:"), gbc);
        
        brightnessSlider = new JSlider(0, 100, 50);
        brightnessSlider.setMajorTickSpacing(25);
        brightnessSlider.setPaintTicks(true);
        brightnessSlider.setPaintLabels(true);
        gbc.gridy = 2;
        controlPanel.add(brightnessSlider, gbc);
        
        setBrightnessBtn = new JButton("Set Brightness");
        setBrightnessBtn.addActionListener(e -> {
            String selected = deviceList.getSelectedValue();
            if (selected != null) {
                String deviceId = selected.split(" - ")[0];
                int brightness = brightnessSlider.getValue();
                if (facade.setLightBrightness(deviceId, brightness)) {
                    JOptionPane.showMessageDialog(this, "Brightness set to " + brightness + "%");
                    refresh();
                }
            }
        });
        gbc.gridy = 3;
        controlPanel.add(setBrightnessBtn, gbc);
        
        // Add new light panel
        JPanel addPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc2 = new GridBagConstraints();
        gbc2.insets = new Insets(5, 5, 5, 5);
        gbc2.anchor = GridBagConstraints.WEST;
        
        addPanel.setBorder(BorderFactory.createTitledBorder("Add New Light"));
        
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
        lightTypeCombo = new JComboBox<>(new String[]{"LED", "Incandescent"});
        addPanel.add(lightTypeCombo, gbc2);
        
        JButton addBtn = new JButton("Add Light");
        addBtn.addActionListener(e -> {
            String id = deviceIdField.getText();
            String name = nameField.getText();
            String location = locationField.getText();
            String type = (String) lightTypeCombo.getSelectedItem();
            
            if (id.isEmpty() || name.isEmpty() || location.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!");
                return;
            }
            
            if (type.equals("LED")) {
                facade.addLEDLight(id, name, location, 0, 3000);
            } else {
                facade.addIncandescentLight(id, name, location, 0, 60);
            }
            
            deviceIdField.setText("");
            nameField.setText("");
            locationField.setText("");
            refresh();
            JOptionPane.showMessageDialog(this, "Light added!");
        });
        gbc2.gridx = 0; gbc2.gridy = 4; gbc2.gridwidth = 2;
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
        List<Device> lights = facade.getAllLights();
        for (Device light : lights) {
            String display = light.getDeviceId() + " - " + light.getName() + " (" + light.getLocation() + ")";
            listModel.addElement(display);
        }
    }
}

