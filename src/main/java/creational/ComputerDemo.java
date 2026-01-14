package creational;

public class ComputerDemo {
    public static void main(String[] args) {
        Computer basic = new Computer.Builder("Intel i3")
                .ram(8)
                .storage(256)
                .build();
        System.out.println("Basic PC: " + basic);

        Computer gaming = new Computer.Builder("AMD Ryzen 7")
                .ram(32)
                .storage(1000)
                .gpu("RTX 4080")
                .build();
        System.out.println("Gaming PC: " + gaming);
    }
}