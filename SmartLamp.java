public class SmartLamp extends SmartDevice implements Connectable {

    // Constructor untuk meneruskan ipAddress ke parent (SmartDevice)
    public SmartLamp(String ipAddress) {
        super(ipAddress);
    }

    // Hasil Quick Fix VS Code untuk override turnOn()
    @Override
    public void turnOn() {
        System.out.println("[STATUS] Lampu menyala terang dengan IP " + ipAddress);
    }

    // Hasil Quick Fix VS Code untuk override connectWifi()
    @Override
    public void connectWifi() {
        System.out.println("[WIFI] Lampu terhubung ke WiFi rumah");
    }
}