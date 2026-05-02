public class MainHub {
    public static void main(String[] args) {
        // Instansiasi SmartLamp dan simpan dalam wadah SmartDevice (Upcasting)
        SmartDevice device = new SmartLamp("192.168.1.10");

        // Memanggil method turnOn()
        device.turnOn();

        // Menggunakan teknik Downcasting agar bisa memanggil connectWifi()
        // // Downcasting: Mengubah tipe referensi 'device' kembali ke 'SmartLamp' agar bisa mengakses fitur interface Connectable
        if (device instanceof SmartLamp) {
            SmartLamp lamp = (SmartLamp) device;
            lamp.connectWifi();
        }
    }
}