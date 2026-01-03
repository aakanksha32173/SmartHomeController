package com.smarthome.views;

import com.smarthome.facade.SmartHomeFacade;
import com.smarthome.models.Device;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Map;

/**
 * View for displaying all devices
 */
public class DeviceListView extends JPanel {
    private SmartHomeFacade facade;
    private JList<String> deviceList;
    private DefaultListModel<String> listModel;
    private JTextArea statusArea;
    
    public DeviceListView(SmartHomeFacade facade) {
        this.facade = facade;
        initializeUI();
    }
    
    private void initializeUI() {
        setLayout(new BorderLayout());
        
        // Device list
        JPanel listPanel = new JPanel(new BorderLayout());
        listPanel.setBorder(BorderFactory.createTitledBorder("All Devices"));
        
        listModel = new DefaultListModel<>();
        deviceList = new JList<>(listModel);
        deviceList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        deviceList.addListSelectionListener(e -> updateStatusDisplay());
        
        JScrollPane listScroll = new JScrollPane(deviceList);
        listPanel.add(listScroll, BorderLayout.CENTER);
        
        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.addActionListener(e -> refresh());
        listPanel.add(refreshBtn, BorderLayout.SOUTH);
        
        // Status display
        JPanel statusPanel = new JPanel(new BorderLayout());
        statusPanel.setBorder(BorderFactory.createTitledBorder("Device Status"));
        
        statusArea = new JTextArea(20, 40);
        statusArea.setEditable(false);
        statusArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        JScrollPane statusScroll = new JScrollPane(statusArea);
        statusPanel.add(statusScroll, BorderLayout.CENTER);
        
        // Add panels
        add(listPanel, BorderLayout.WEST);
        add(statusPanel, BorderLayout.CENTER);
        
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
        List<Device> devices = facade.getAllDevices();
        for (Device device : devices) {
            String type = device.getClass().getSimpleName();
            String display = device.getDeviceId() + " - " + device.getName() + " (" + type + ")";
            listModel.addElement(display);
        }
    }
}

