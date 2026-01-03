# Smart Home Controller System

A comprehensive smart home controller system built with Java, following MVC (Model-View-Controller) architecture and implementing the Facade design pattern.

## Architecture

### MVC Pattern
- **Models**: Device classes representing physical devices (Lights, Temperature Controllers, Locks, Doors)
- **Views**: Java Swing UI components for user interaction
- **Controllers**: Business logic handlers for each device type

### Facade Pattern
The `SmartHomeFacade` class provides a unified, simplified interface to interact with all subsystems, hiding the complexity of the underlying controllers.

## Features

### Device Types

1. **Lights**
   - LED Lights (with color temperature control)
   - Incandescent Lights (with wattage specification)
   - Brightness control (0-100%)
   - Turn on/off functionality

2. **Temperature Controllers**
   - Current and target temperature monitoring
   - Operation modes: AUTO, HEAT, COOL
   - Temperature adjustment

3. **Smart Locks**
   - Passcode-based authentication
   - Lock/unlock functionality
   - Passcode change capability
   - Lockout protection after failed attempts

4. **Normal Doors**
   - Simple open/close functionality
   - No authentication required

## Project Structure

```
smarthomecontroller/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── smarthome/
│                   ├── models/          # Device models
│                   ├── controllers/     # Business logic controllers
│                   ├── views/           # Swing UI components
│                   ├── facade/          # Facade pattern implementation
│                   └── SmartHomeApplication.java  # Main entry point
└── README.md
```

## Building and Running

### Prerequisites
- Java JDK 8 or higher
- No external dependencies required (uses standard Java libraries)

### Compilation

```bash
# Compile all Java files
javac -d build/classes src/main/java/com/smarthome/**/*.java

# Or use the provided compile script
./compile.sh
```

### Running

```bash
# Run the application
java -cp build/classes com.smarthome.SmartHomeApplication

# Or use the provided run script
./run.sh
```

## Usage

1. Launch the application
2. Navigate through tabs:
   - **Lights**: Manage all lighting devices
   - **Temperature**: Control HVAC systems
   - **Locks & Doors**: Manage security devices
   - **All Devices**: View all devices in one place

3. For each device type:
   - View device list
   - Select a device to see its status
   - Control device operations (turn on/off, adjust settings)
   - Add new devices

## Design Patterns Used

1. **MVC (Model-View-Controller)**
   - Separation of concerns
   - Models represent data
   - Views handle UI
   - Controllers manage business logic

2. **Facade Pattern**
   - Simplified interface to complex subsystem
   - Single entry point for all device operations
   - Reduces coupling between UI and controllers

3. **Template Method Pattern**
   - Base `Device` class defines common structure
   - Subclasses implement specific behavior

4. **Object-Oriented Principles**
   - Inheritance (Device -> Light, TemperatureController, etc.)
   - Polymorphism (different device types)
   - Encapsulation (private fields with public methods)
   - Abstraction (abstract Device and Light classes)

## Default Devices

The application comes with pre-configured devices for demonstration:
- LED Light in Living Room
- Incandescent Light in Bedroom
- Temperature Controller in Living Room
- Smart Lock on Front Door (default passcode: 1234)
- Normal Door at Back Door

## Future Enhancements

- Device scheduling and automation
- Remote access via network
- Device grouping and scenes
- Energy consumption monitoring
- Mobile app integration
- Voice control support

## License

This project is provided as-is for educational purposes.

