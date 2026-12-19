/**
 * A checked exception for a delivery line whose quantity is zero or negative.
 */
class InvalidQuantityException extends Exception {
    InvalidQuantityException(int lineNumber, int quantity) {
        super("Invalid quantity " + quantity + " on line " + lineNumber);
    }
}