package ua.edu.ucu.apps.orders.delivery;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import ua.edu.ucu.apps.orders.order.Item;

/** Delivery by Ukrposhta. */
public class PostDeliveryStrategy implements Delivery {
    private static final AtomicLong NEXT_TRACKING = new AtomicLong(1);

    @Override
    public String deliver(List<Item> items) {
        Objects.requireNonNull(items, "items");
        return "Ukrposhta: %d item(s), tracking UA%09dUA".formatted(items.size(), NEXT_TRACKING.getAndIncrement());
    }
}
