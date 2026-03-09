
package com.example.map;

import java.util.HashMap;
import java.util.Map;

/**
 * Flyweight Factory
 * Caches MarkerStyle objects so identical styles are reused.
 */
public class MarkerStyleFactory {

    private final Map<String, MarkerStyle> cache = new HashMap<>();

    public MarkerStyle get(String shape, String color, int size, boolean filled) {

        String key = shape + "|" + color + "|" + size + "|" + (filled ? "F" : "O");

        if (!cache.containsKey(key)) {
            MarkerStyle style = new MarkerStyle(shape, color, size, filled);
            cache.put(key, style);
        }

        return cache.get(key);
    }

    public int cacheSize() {
        return cache.size();
    }
}