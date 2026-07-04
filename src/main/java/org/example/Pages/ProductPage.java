package org.example.Pages;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

public class ProductPage {

    public static final Target BTN_ADD_TO_CART = Target.the("Boton Add to cart")
            .located(By.xpath("//a[text()='Add to cart']"));
}