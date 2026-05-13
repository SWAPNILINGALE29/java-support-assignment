package com.assignment;

public class Task2Analysis {

    /*
     * 1. ConcurrentModificationException occurs when
     * a collection is modified while iterating over it.
     *
     * 2. Most likely code pattern:
     *
     * for(Transaction t : transactions) {
     *     transactions.remove(t);
     * }
     *
     * The collection is being modified during iteration.
     *
     * 3. Minimal safe fix:
     * Use Iterator.remove() instead of modifying
     * the collection directly inside the loop.
     *
     * Example:
     *
     * Iterator<Transaction> iterator =
     * transactions.iterator();
     *
     * while(iterator.hasNext()) {
     *     Transaction t = iterator.next();
     *     iterator.remove();
     * }
     */
}