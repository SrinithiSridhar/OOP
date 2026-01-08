class Main {
    static mark: number = 50;

    static checkResult(): void {
        if (Main.mark > 50) {
            console.log("Pass");
        } else {
            console.log("Fail");
        }
    }
}

// Function entry point
function main(): void {
    Main.checkResult();
}

main();
