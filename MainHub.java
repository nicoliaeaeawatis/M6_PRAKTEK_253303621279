public class MainHub {
    public static void main(String[] args) {
        System.out.println("=== SMART HOME HUB ===");

        // 1. Instansiasi & Upcasting
        // Objek SmartLamp disimpan dalam wadah tipe SmartDevice
        SmartDevice device = new SmartLamp("192.168.1.10");

        // 2. Memanggil method turnOn()
        device.turnOn();

        System.out.println("---------------------------------");

        // 3. Teknik Downcasting
        // // DOWNCASTING: Mengonversi kembali referensi 'device' (SmartDevice) ke tipe aslinya (SmartLamp) 
        // // agar program bisa mengenali tombol/method 'connectWifi()' yang tidak ada di SmartDevice.
        SmartLamp lamp = (SmartLamp) device;

        // 4. Memanggil method hasil downcasting
        lamp.connectWifi();

        System.out.println("=================================");
    }
}