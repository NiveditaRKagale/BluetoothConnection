package bluetoothconnection;
public class Main {
    public static void main(String[] args) {
        BluetoothManager bm = new BluetoothManager();
        BluetoothDevice d1 = new BluetoothDevice("Speaker", "001");
        BluetoothDevice d2 = new BluetoothDevice("Headphones", "002");
        bm.pairDevice(d1);
        bm.pairDevice(d2);
        bm.showDevices();
        bm.connectDevice(d1);
        bm.disconnectDevice();
    }
}