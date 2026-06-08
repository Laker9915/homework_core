package ru.laker;

import java.math.BigDecimal;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DataAggregator {

    private final OtherServiceStub stub = new OtherServiceStub();

    public ProductInfo aggregateProductInfo(String productName) {

        CompletableFuture<BigDecimal> futurePrice = CompletableFuture
                .supplyAsync(() -> stub.fetchPrice(productName))
                .exceptionally(ex -> BigDecimal.ZERO);
        CompletableFuture<String> futureDescription = CompletableFuture
                .supplyAsync(() -> stub.fetchDescription(productName))
                .exceptionally(ex -> "Нет данных");
        CompletableFuture<Double> futureRating = CompletableFuture
                .supplyAsync(() -> stub.fetchRating(productName))
                .exceptionally(ex -> Double.valueOf(0.0d));

        try {
            return futurePrice
                    .thenCombineAsync(futureDescription, (price, desc) -> {
                        ProductInfo productInfo = new ProductInfo();
                        productInfo.setName(productName);
                        productInfo.setPrice(price);
                        productInfo.setDescription(desc);
                        return productInfo;
                    })
                    .thenCombineAsync(futureRating, (productInfo, rating) -> {
                        productInfo.setRating(rating);
                        return productInfo;
                    })
                    .get(5, TimeUnit.SECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException ex) {
            throw new RuntimeException(ex);
        }
    }
}
