package minicomputer.hardware;

public class Keyboard implements Connectable {
    @Override
    public String getName() {
        return "Keyboard";
    }

    @Override
    public String connect() {
        return "Keyboard connected and ready for typing.";
    }

    @Override
    public String disconnect() {
        return "Keyboard disconnected.";
    }
}
