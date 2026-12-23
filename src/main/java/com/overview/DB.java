package com.overview;

import com.overview.dao.entity.Book;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

public final class DB {
    // Shared by ALL requests on ALL threads, so thread-safe collections only
    public static final Map<Integer, Book> BOOKS = new ConcurrentHashMap<>();
    public static final Map<String, List<Integer>> CARTS = new ConcurrentHashMap<>();
    private static final AtomicInteger NEXT_ID = new AtomicInteger(3);

    static {
        BOOKS.put(1, new Book(1, "Dune", 12.50));
        BOOKS.put(2, new Book(2, "Emma", 8.00));
    }

    public static int nextId() { return NEXT_ID.getAndIncrement(); }

    public static List<Integer> cartOf(String user) {
        return CARTS.computeIfAbsent(user, u -> new CopyOnWriteArrayList<>());
    }

    private DB() {}
}