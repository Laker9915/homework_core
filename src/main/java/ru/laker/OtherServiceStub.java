package ru.laker;

import java.math.BigDecimal;
import java.util.concurrent.ThreadLocalRandom;

public class OtherServiceStub {

    private int minDelay = 1000;
    private int maxDelay = 3000;

    private final ThreadLocalRandom random = ThreadLocalRandom.current();

    public BigDecimal fetchPrice(String name) {
        simulateWork("Price service");
        return BigDecimal.TEN;
    }

    public String fetchDescription(String name) {
        simulateWork("Description service");
        return "Huawei";
    }

    public Double fetchRating(String name) {
        simulateWork("Rating service");
        return Double.valueOf(4.9d);
    }

    private void simulateWork(String serviceName) {
        try {
            Thread.sleep(random.nextInt(minDelay, maxDelay + 1));
            if (random.nextInt(1, 6) == 1) {
                throw new RuntimeException(serviceName + " is unavailable");
            }
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            System.out.println(Thread.currentThread().getName() + " was interrupted while calling " + serviceName);
        }
    }
}
