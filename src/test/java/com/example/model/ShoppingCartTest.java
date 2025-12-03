package com.example.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ShoppingCartTest {

    @Test
    void CA01_debeAgregarProducto() {
        ShoppingCart cart = new ShoppingCart();
        Product p = new Product("A", "Producto A", 10);

        cart.addProduct(p, 1);

        assertEquals(1, cart.getTotalItems());
        assertEquals(10, cart.getTotalAmount(), 0.001);
    }

    @Test
    void CA02_debeActualizarCantidad() {
        ShoppingCart cart = new ShoppingCart();
        Product p = new Product("A", "Producto A", 10);

        cart.addProduct(p, 1);
        cart.updateQuantity("A", 3);

        assertEquals(3, cart.getTotalItems());
        assertEquals(30, cart.getTotalAmount(), 0.001);
    }

    @Test
    void CA03_debeEliminarProducto() {
        ShoppingCart cart = new ShoppingCart();
        Product p = new Product("A", "Producto A", 10);

        cart.addProduct(p, 1);
        cart.removeProduct("A");

        assertTrue(cart.isEmpty());
    }

    @Test
    void CA04_debeIncrementarCantidadAlAgregarElMismoProducto() {
        ShoppingCart cart = new ShoppingCart();
        Product p = new Product("A", "Producto A", 10);

        cart.addProduct(p, 1);
        cart.addProduct(p, 2);

        assertEquals(3, cart.getTotalItems());
        assertEquals(30, cart.getTotalAmount(), 0.001);
    }

    @Test
    void CA05_debeLanzarErrorAlEliminarProductoInexistente() {
        ShoppingCart cart = new ShoppingCart();

        Exception ex = assertThrows(IllegalArgumentException.class,
                () -> cart.removeProduct("X"));

        assertTrue(ex.getMessage().contains("no está en el carrito"));
    }
}
