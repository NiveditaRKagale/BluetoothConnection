package bluetoothconnection;
class BluetoothDevice {
    String name;
    String address;
    String status;
    BluetoothDevice(String name, String address) {
        this.name = name;
        this.address = address;
        this.status = "DISCONNECTED";
	}
   void display() {
        System.out.println("Device Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Status: " + status);
        System.out.println();
    }
}