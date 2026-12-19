package dev.lucas.shop;

/** Thrown when a purchase cannot happen (not enough coins, unknown item, ...). */
public class PurchaseException extends Exception {
    public PurchaseException(String message) {
        super(message);
    }
}
