package testEnum;

import java.io.PrintStream;

enum OrderStatus {
    PENDING(1),
    PROCESSING(2),
    COMPLETED(3);

    private final int code;

    OrderStatus(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }
}

public class TestEnum {
    public static void main(String[] args) {

        OrderStatus status = OrderStatus.COMPLETED;

        System.out.println(status);
        System.out.println(status.getCode());
        System.out.println(OrderStatus.values());

        

        for (OrderStatus s : OrderStatus.values()) {
            System.out.println(s.getCode() + " : " + s);
        }

        PrintStream printStream = System.out;
        printStream.println(status.ordinal());


    }
}