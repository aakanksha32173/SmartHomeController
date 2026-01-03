package com.smarthome;

import com.smarthome.facade.SmartHomeFacade;
import com.smarthome.views.MainView;
import javax.swing.SwingUtilities;

/**
 * Main application entry point
 * Smart Home Controller System
 */
public class SmartHomeApplication {
    
    public static void main(String[] args) {
        // Create facade instance
        SmartHomeFacade facade = new SmartHomeFacade();
        
        // Launch UI on Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            MainView mainView = new MainView(facade);
            mainView.setVisible(true);
        });
    }
}

