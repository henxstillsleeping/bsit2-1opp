public interface Refundable {

    // TODO 1: abstract method, no body, ends with a semicolon.
    String refund();

    // TODO 2: default method that prints "  " + refund()
    default void printRefundNotice() {
        System.out.println("  " + refund());
    }
}
