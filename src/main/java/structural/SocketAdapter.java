package structural;

public class SocketAdapter implements Voltage120V {
    private Socket socket = new Socket();

    public int getVolts() {
        return socket.getVolt().getVolts() / 10;//Convert to 12V
    }
}