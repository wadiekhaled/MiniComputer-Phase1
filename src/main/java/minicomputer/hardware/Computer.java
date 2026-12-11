package minicomputer.hardware;

import java.util.ArrayList;

public class Computer {
    private final String name;
    private CPU cpu;
    private RAM ram;
    private Storage storage;
    private boolean poweredOn;
    private final ArrayList<Connectable> devices = new ArrayList<>();

    public Computer(String name, CPU cpu, RAM ram, Storage storage) {
        if (cpu == null || ram == null || storage == null) {
            throw new IllegalArgumentException("The computer needs a CPU, RAM and storage.");
        }
        if (name == null || name.trim().equals("")) {
            name = "Computer";
        }
        this.name = name;
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;
    }

    public boolean powerOn() {
        if (poweredOn) {
            return false;
        }
        cpu.resetRegisters();
        poweredOn = true;
        return true;
    }

    public boolean shutDown() {
        if (!poweredOn) {
            return false;
        }
        poweredOn = false;
        return true;
    }

    public boolean isPoweredOn() {
        return poweredOn;
    }

    public CPU getCpu() {
        return cpu;
    }

    public RAM getRam() {
        return ram;
    }

    public Storage getStorage() {
        return storage;
    }

    public boolean replaceCpu(CPU newCpu) {
        if (poweredOn || newCpu == null) {
            return false;
        }
        cpu = newCpu;
        return true;
    }

    public boolean replaceRam(RAM newRam) {
        if (poweredOn || newRam == null) {
            return false;
        }
        ram = newRam;
        return true;
    }

    public boolean replaceStorage(Storage newStorage) {
        if (poweredOn || newStorage == null) {
            return false;
        }
        storage = newStorage;
        return true;
    }

    public String connectDevice(Connectable device) {
        if (device == null || devices.contains(device)) {
            return null;
        }
        devices.add(device);
        return device.connect();
    }

    public String disconnectDevice(Connectable device) {
        if (!devices.remove(device)) {
            return null;
        }
        return device.disconnect();
    }

    public String getConnectedDevices() {
        if (devices.isEmpty()) {
            return "No devices connected.";
        }
        String names = "Connected devices:";
        for (Connectable device : devices) {
            names += "\n- " + device.getName();
        }
        return names;
    }

    public String getSpecifications() {
        String status = "OFF";
        if (poweredOn) {
            status = "ON";
        }
        return "Computer: " + name + " (" + status + ")\n"
                + cpu.getSpecifications() + "\n"
                + "RAM: " + ram.getTotalMB() + " MB total\n"
                + storage.getSpecifications();
    }
}
