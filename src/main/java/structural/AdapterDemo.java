package structural;

public class AdapterDemo {
    public static void main(String[] args) {
        Socket socket = new Socket();
        System.out.println("Original socket: " + socket.getVolt().getVolts() + "V");

        SocketAdapter adapter = new SocketAdapter();
        System.out.println("Adapter output: " + adapter.getVolts() + "V");
    }
}