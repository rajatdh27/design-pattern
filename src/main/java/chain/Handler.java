package chain;
import model.License;

public abstract class Handler {
    protected Handler nextHandler;
    public void setNext(Handler nextHandler) {
        this.nextHandler = nextHandler;
    }
    public abstract void handle(License license);
}