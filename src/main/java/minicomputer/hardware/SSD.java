package minicomputer.hardware;

public class SSD extends Storage {
    public SSD(String name, int totalGB) {
        super(name, totalGB);
    }

    @Override
    public String read(int amountGB) {
        if (!canRead(amountGB)) {
            return null;
        }
        return "SSD read " + amountGB + " GB at a simulated 550 MB/s.";
    }

    @Override
    public String write(int amountGB) {
        if (!store(amountGB)) {
            return null;
        }
        return "SSD wrote " + amountGB + " GB at a simulated 450 MB/s.";
    }

    @Override
    public String getSpecifications() {
        return super.getSpecifications() + " (SSD)";
    }
}
