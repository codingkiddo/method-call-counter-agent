package com.codingkiddo.agent;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.LongAdder;

public class Counter {

    private static final ConcurrentHashMap<String, LongAdder> COUNTS = new ConcurrentHashMap<>();

    static void inc(String methodKey) {
        COUNTS.computeIfAbsent(methodKey, k -> new LongAdder()).increment();
    }
}
