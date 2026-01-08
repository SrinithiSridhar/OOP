"use strict";
Object.defineProperty(exports, "__esModule", { value: true });
var Payment_1 = require("./Payment");
var Payment_System = /** @class */ (function () {
    function Payment_System() {
    }
    Payment_System.main = function () {
        // Object creation
        var obj1 = new Payment_1.Payment();
        var obj2 = new Payment_1.Payment();
        // Object 1
        console.log("Method calling from Obj 1");
        obj1.setMethod("UPI");
        obj1.setAmount(1250000);
        obj1.printDetails();
        // Object 2
        console.log("Method calling from Obj 2");
        obj2.setMethod("Cash");
        obj2.setAmount(1250000);
        obj2.printDetails();
    };
    return Payment_System;
}());
// Call main method
Payment_System.main();
