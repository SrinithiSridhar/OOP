var UPI = /** @class */ (function () {
    function UPI() {
    }
    UPI.prototype.pay = function () {
        console.log("Payment done using UPI");
    };
    return UPI;
}());
var cash = /** @class */ (function () {
    function cash() {
    }
    cash.prototype.pay = function () {
        console.log("Payment done using cash on delivery");
    };
    return cash;
}());
var upiPayment = new UPI();
upiPayment.pay();
var cashPayment = new cash();
cashPayment.pay();
