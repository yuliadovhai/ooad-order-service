package ua.edu.ucu.apps.orders.order;

import java.io.PrintStream;
import java.util.Objects;

/** An observer of our own (README, Part 2): logs every status change. Order was not changed for it. */
public class LoggingOrderObserver implements OrderObserver {
    private final PrintStream out;

    public LoggingOrderObserver() {
        this(System.out);
    }

    public LoggingOrderObserver(PrintStream out) {
        this.out = Objects.requireNonNull(out, "out");
    }

    @Override
    public void update(Order order, OrderStatus status) {
        out.printf("[log] order #%d -> %s (%.2f UAH)%n", order.getId(), status, order.calculateTotalPrice());
    }
}
