package org.example.Tasks;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;

public class SeleccionarProducto implements Task {
    private final String nombreProducto;

    public SeleccionarProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        Target linkProducto = Target.the("Link del producto " + nombreProducto)
                .located(By.xpath("//a[text()='" + nombreProducto + "']"));
        actor.attemptsTo(
                Click.on(linkProducto)
        );
    }

    public static Performable withName(String nombreProducto) {
        return new SeleccionarProducto(nombreProducto);
    }
}