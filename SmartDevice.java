public abstract class SmartDevice {
    // Atribut dengan akses protected agar bisa diakses oleh subclass
    protected String ipAddress;

    // Constructor untuk mengeset ipAddress
    public SmartDevice(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    // Abstract method: Wajib di-override oleh kelas biasa (SmartLamp)
    public abstract void turnOn();
}