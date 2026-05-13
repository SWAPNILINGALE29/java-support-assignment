package com.assignment;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

class StatementRecord {
}

public class Task3 {

    // FIX: AtomicInteger used to make counter thread-safe
    private AtomicInteger processedCount = new AtomicInteger(0);

    public void process(List<StatementRecord> records)
            throws InterruptedException {

        ExecutorService executor =
                Executors.newFixedThreadPool(10);

        for (StatementRecord record : records) {

            executor.submit(() -> {

                processRecord(record);

                // FIX: incrementAndGet prevents race condition
                processedCount.incrementAndGet();
            });
        }

        executor.shutdown();

        executor.awaitTermination(5, TimeUnit.MINUTES);
    }

    private void processRecord(StatementRecord record) {

    }

    public int getProcessedCount() {
        return processedCount.get();
    }
}