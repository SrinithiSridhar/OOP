"use strict";
Object.defineProperty(exports, "__esModule", { value: true });
exports.Payment = void 0;
var Payment = /** @class */ (function () {
    function Payment() {
    }
    Payment.prototype.setMethod = function (method) {
        this.pay_method = method;
    };
    Payment.prototype.setAmount = function (amount) {
        this.amount = amount;
    };
    Payment.prototype.printDetails = function () {
        console.log("Payment by: ".concat(this.pay_method, "  Amount: ").concat(this.amount));
    };
    return Payment;
}());
exports.Payment = Payment;
