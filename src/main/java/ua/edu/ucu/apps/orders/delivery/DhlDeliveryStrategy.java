package ua.edu.ucu.apps.orders.delivery;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import ua.edu.ucu.apps.orders.order.Item;

/** Delivery by DHL. */
public class DhlDeliveryStrategy implements Delivery {
    private static final AtomicLong NEXT_TRACKING = new AtomicLong(1);

    @Override
    public String deliver(List<Item> items) {
        Objects.requireNonNull(items, "items");
        return "DHL: %d item(s), tracking DHL-%06d".formatted(items.size(), NEXT_TRACKING.getAndIncrement());
    }
}
