public abstract class SmartDevice {
    protected String ipAddress;

    // Constructor untuk menset ipAddress
    public SmartDevice(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    // Abstract method yang wajib diimplementasikan oleh subclass
    public abstract void turnOn();
}