class SmartHome {
    // Single method simulating overloading
    turnOn(device: string, secondOrHours?: string | number): void {
        if (secondOrHours === undefined) {
            // Only one device
            console.log(`${device} is turned ON!`);
        } else if (typeof secondOrHours === "string") {
            // Two devices
            console.log(`${device} and ${secondOrHours} are turned ON!`);
        } else if (typeof secondOrHours === "number") {
            // Device for specific hours
            console.log(`${device} is turned ON for ${secondOrHours} hours!`);
        }
    }
}

// Usage
const home = new SmartHome();

home.turnOn("Light");
home.turnOn("Fan", "Heater");
home.turnOn("AC", 5);
