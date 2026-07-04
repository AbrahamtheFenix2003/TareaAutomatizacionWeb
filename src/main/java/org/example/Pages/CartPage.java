package org.example.Pages;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

public class CartPage {

    public static final Target LINK_CART = Target.the("Link del carrito en el nav")
            .located(By.id("cartur"));

    public static Target filaProducto(String nombreProducto) {
        return Target.the("Fila del producto en el carrito")
                .located(By.xpath("//td[contains(text(),'" + nombreProducto + "')]"));
    }
}