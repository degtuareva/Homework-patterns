package structural;

public class Socket {
    public Voltage120V getVolt() {
        return new Voltage120V() {

            public int getVolts() {
                {
                    return 120;
                }
            }
        };
    }
}