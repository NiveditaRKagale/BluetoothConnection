package bluetoothconnection;
import java.util.ArrayList;
class BluetoothManager {
    ArrayList<BluetoothDevice> devices = new ArrayList<>();
    BluetoothDevice connectedDevice = null;
    void pairDevice(BluetoothDevice d) {
        devices.add(d);
        d.status = "PAIRED";
        System.out.println(d.name + " paired");
    }
    void connectDevice(BluetoothDevice d) {
        if (connectedDevice != null) {
            System.out.println("Already one device connected");
            return;
        }
        if (!devices.contains(d)) {
            System.out.println("Device not paired");
            return;
        }
        connectedDevice = d;
        d.status = "CONNECTED";
        System.out.println(d.name + " connected");
    }
    void disconnectDevice() {
        if (connectedDevice != null) {
            System.out.println(connectedDevice.name + " disconnected");
            connectedDevice.status = "PAIRED";
            connectedDevice = null;
        } else {
            System.out.println("No device connected");
        }
    }
    void showDevices() {
        for (BluetoothDevice d : devices) {
            d.display();
        }
    }
}
