package com.smarthome.views;

import com.smarthome.facade.SmartHomeFacade;
import javax.swing.*;

/**
 * Main view window for Smart Home Controller
 * Uses Java Swing for UI
 */
public class MainView extends JFrame {
    private SmartHomeFacade facade;
    private JTabbedPane tabbedPane;
    private LightView lightView;
    private TemperatureView temperatureView;
    private LockView lockView;
    private DeviceListView deviceListView;
    
    public MainView(SmartHomeFacade facade) {
        this.facade = facade;
        initializeUI();
        setupDefaultDevices();
    }
    
    private void initializeUI() {
        setTitle("Smart Home Controller System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 700);
        setLocationRelativeTo(null);
        
        // Create tabbed pane
        tabbedPane = new JTabbedPane();
        
        // Create views
        lightView = new LightView(facade);
        temperatureView = new TemperatureView(facade);
        lockView = new LockView(facade);
        deviceListView = new DeviceListView(facade);
        
        // Add tabs
        tabbedPane.addTab("Lights", lightView);
        tabbedPane.addTab("Temperature", temperatureView);
        tabbedPane.addTab("Locks & Doors", lockView);
        tabbedPane.addTab("All Devices", deviceListView);
        
        add(tabbedPane);
        
        // Menu bar
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);
        menuBar.add(fileMenu);
        
        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                "Smart Home Controller System\n" +
                "MVC Architecture with Facade Pattern\n" +
                "Version 1.0",
                "About",
                JOptionPane.INFORMATION_MESSAGE);
        });
        helpMenu.add(aboutItem);
        menuBar.add(helpMenu);
        
        setJMenuBar(menuBar);
    }
    
    private void setupDefaultDevices() {
        // Add some default devices for demonstration
        facade.addLEDLight("LED1", "Living Room LED", "Living Room", 0, 3000);
        facade.addIncandescentLight("INC1", "Bedroom Light", "Bedroom", 0, 60);
        facade.addTemperatureController("TEMP1", "Main Thermostat", "Living Room", 22.0, 22.0);
        facade.addSmartLock("LOCK1", "Front Door Lock", "Front Door", "1234");
        facade.addNormalDoor("DOOR1", "Back Door", "Back Door");
        
        // Refresh all views
        refreshAllViews();
    }
    
    public void refreshAllViews() {
        lightView.refresh();
        temperatureView.refresh();
        lockView.refresh();
        deviceListView.refresh();
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SmartHomeFacade facade = new SmartHomeFacade();
            MainView view = new MainView(facade);
            view.setVisible(true);
        });
    }
}

