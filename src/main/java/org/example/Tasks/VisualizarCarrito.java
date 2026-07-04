package org.example.Tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.example.Pages.CartPage;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class VisualizarCarrito implements Task {
    private final String nombreProducto;

    public VisualizarCarrito(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(CartPage.LINK_CART),
                WaitUntil.the(CartPage.filaProducto(nombreProducto), isVisible())
                        .forNoMoreThan(15).seconds()
        );
    }

    public static Performable yVerProducto(String nombreProducto) {
        return new VisualizarCarrito(nombreProducto);
    }
}