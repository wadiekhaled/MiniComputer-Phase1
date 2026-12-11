package minicomputer.hardware;

public class Printer implements Connectable {
    @Override
    public String getName() {
        return "Printer";
    }

    @Override
    public String connect() {
        return "Printer connected and ready to print.";
    }

    @Override
    public String disconnect() {
        return "Printer disconnected.";
    }
}
