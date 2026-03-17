package com.balajikirana.model;

/**
 * Represents a product in the store.
 * Using a record for a concise, immutable data carrier.
 *
 * @param id    The unique identifier for the product (e.g., 1, 2, 3).
 * @param name  The name of the product (e.g., "Parle-G Biscuit").
 * @param price The price of a single unit of the product.
 */
public record Product(int id, String name, double price) {
    // The record automatically provides a constructor, getters (id(), name(), price()),
    // and standard methods like toString(), equals(), and hashCode().
}