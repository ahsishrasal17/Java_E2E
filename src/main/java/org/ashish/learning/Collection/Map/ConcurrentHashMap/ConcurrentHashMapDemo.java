package org.ashish.learning.Collection.Map.ConcurrentHashMap;


import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ConcurrentHashMapDemo {

    public static void main(String[] args) throws InterruptedException {

        Map<String, Long> balances = new ConcurrentHashMap<>();

        // 1. putIfAbsent(k, v): insert ONLY if key is missing
        //    returns null if inserted, otherwise the existing value
        System.out.println("1a putIfAbsent ACC1 -> " + balances.putIfAbsent("ACC1", 5000L)); // null (inserted)
        System.out.println("1b putIfAbsent ACC1 -> " + balances.putIfAbsent("ACC1", 9999L)); // 5000 (NOT overwritten)
        System.out.println("   map = " + balances);

        // 2. computeIfAbsent(k, fn): if missing, compute value and insert
        //    fn runs only when key is absent; returns the current value
        System.out.println("2a computeIfAbsent ACC2 -> " + balances.computeIfAbsent("ACC2", k -> 1000L)); // 1000 (created)
        System.out.println("2b computeIfAbsent ACC2 -> " + balances.computeIfAbsent("ACC2", k -> 7777L)); // 1000 (fn NOT run)
        System.out.println("   map = " + balances);

        // 3. computeIfPresent(k, fn): if present, recompute
        //    absent key -> nothing happens, returns null
        System.out.println("3a computeIfPresent ACC1 -> " + balances.computeIfPresent("ACC1", (k, v) -> v + 500)); // 5500
        System.out.println("3b computeIfPresent ACC9 -> " + balances.computeIfPresent("ACC9", (k, v) -> v + 500)); // null (not added)
        System.out.println("   map = " + balances);

        // 4. compute(k, fn): recompute whether present or absent
        //    v is null when absent; returning null REMOVES the key
        System.out.println("4a compute ACC1 (withdraw 200) -> " + balances.compute("ACC1", (k, v) -> v - 200)); // 5300
        System.out.println("4b compute ACC3 (open account) -> " + balances.compute("ACC3", (k, v) -> v == null ? 100L : v)); // 100
        System.out.println("   map = " + balances);

        // 5. merge(k, value, fn): absent -> put value, present -> fn(old, value)
        //    best method for counters and deposits
        System.out.println("5a merge ACC1 (+700) -> " + balances.merge("ACC1", 700L, Long::sum)); // 6000
        System.out.println("5b merge ACC4 (+300) -> " + balances.merge("ACC4", 300L, Long::sum)); // 300 (absent, so value put as is)
        System.out.println("   map = " + balances);

        // 6. replace: three flavours
        //    replace(k, oldV, newV): CAS-style, only if current value equals oldV
        System.out.println("6a replace ACC2 1000->1200 -> " + balances.replace("ACC2", 1000L, 1200L)); // true
        System.out.println("6b replace ACC2 1000->1500 -> " + balances.replace("ACC2", 1000L, 1500L)); // false (value is now 1200)
        //    replace(k, newV): only if key present, returns previous value
        System.out.println("6c replace ACC2 ->2000     -> " + balances.replace("ACC2", 2000L)); // 1200 (old value)
        System.out.println("6d replace ACC8 ->1        -> " + balances.replace("ACC8", 1L));    // null (absent, not added)
        System.out.println("   map = " + balances);

        // 7. remove(k, v): remove ONLY if current value equals v
        System.out.println("7a remove ACC4 (wrong value 999) -> " + balances.remove("ACC4", 999L)); // false
        System.out.println("7b remove ACC4 (right value 300) -> " + balances.remove("ACC4", 300L)); // true
        System.out.println("   map = " + balances);

        // 8. compute returning null removes the key (close account)
        System.out.println("8  compute ACC3 -> null  -> " + balances.compute("ACC3", (k, v) -> null)); // null (removed)
        System.out.println("   map = " + balances);

        // 9. PROOF of atomicity: 8 threads x 10,000 deposits of 1 into ACC1
        //    ACC1 = 6000 now, so expected final = 6000 + 80,000 = 86,000
        ExecutorService pool = Executors.newFixedThreadPool(8);
        for (int t = 0; t < 8; t++) {
            pool.submit(() -> {
                for (int i = 0; i < 10_000; i++) {
                    balances.merge("ACC1", 1L, Long::sum);   // atomic read-modify-write
                }
            });
        }
        pool.shutdown();
        pool.awaitTermination(1, TimeUnit.MINUTES);

        System.out.println("9  ACC1 after 80,000 concurrent deposits = " + balances.get("ACC1") + " (expected 86000)");
    }
}