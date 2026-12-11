package minicomputer.hardware;

public class HDD extends Storage {
    public HDD(String name, int totalGB) {
        super(name, totalGB);
    }

    @Override
    public String read(int amountGB) {
        if (!canRead(amountGB)) {
            return null;
        }
        return "HDD read " + amountGB + " GB at a simulated 150 MB/s.";
    }

    @Override
    public String write(int amountGB) {
        if (!store(amountGB)) {
            return null;
        }
        return "HDD wrote " + amountGB + " GB at a simulated 100 MB/s.";
    }

    @Override
    public String getSpecifications() {
        return super.getSpecifications() + " (HDD)";
    }
}
