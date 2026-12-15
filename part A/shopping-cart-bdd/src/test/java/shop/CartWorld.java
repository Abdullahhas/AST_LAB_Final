package shop;

public class CartWorld {
    public Cart cart;
    public Exception caughtException;

    public void reset() {
        this.cart = new Cart();
        this.caughtException = null;
    }
}