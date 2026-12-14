package com.qa.steps;

import com.qa.pages.LoginPage;
import com.qa.pages.ProductDetailPage;
import com.qa.pages.ProductsPage;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;

import static org.junit.jupiter.api.Assertions.*;

public class CatalogoSteps {

    @Dado("que el usuario está en la pantalla de login")
    public void enLogin() {
        assertTrue(new LoginPage().isDisplayed());
    }

    @Cuando("inicia sesión con usuario {string} y contraseña {string}")
    public void login(String user, String pass) {
        new LoginPage().login(user, pass);
    }

    @Entonces("debería ver el catálogo de productos")
    public void verCatalogo() {
        assertTrue(new ProductsPage().isDisplayed());
    }

    @Cuando("ordena los productos por {string}")
    public void ordenar(String orden) {
        new ProductsPage().sortBy(orden);
    }

    @Entonces("el primer producto debería ser {string} con precio {string}")
    public void primerProducto(String nombre, String precio) {
        ProductsPage productos = new ProductsPage();
        productos.waitForFirstProduct(nombre);
        assertEquals(precio, productos.firstPrice());
    }

    @Cuando("abre el detalle del producto {string}")
    public void abrirDetalle(String nombre) {
        new ProductsPage().openProduct(nombre);
    }

    @Entonces("el detalle debería mostrar {string} con precio {string}")
    public void verDetalle(String nombre, String precio) {
        ProductDetailPage detalle = new ProductDetailPage();
        assertEquals(nombre, detalle.name());
        assertEquals(precio, detalle.price());
    }

    @Cuando("vuelve al catálogo desde el detalle")
    public void volver() {
        new ProductDetailPage().back();
    }
}
