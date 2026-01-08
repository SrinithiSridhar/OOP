
interface Camera {
    takePhoto(): void;
}

interface GPS {
    locate(): void;
}

class SmartDrone implements Camera, GPS {
    takePhoto(): void {
        console.log("Photo taken");
    }

    locate(): void {
        console.log("Location tracked");
    }
}

const d = new SmartDrone();
d.takePhoto();
d.locate();
