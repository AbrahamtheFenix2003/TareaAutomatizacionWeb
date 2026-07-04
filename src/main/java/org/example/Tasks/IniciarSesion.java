package org.example.Tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.example.Pages.HomePage;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class IniciarSesion implements Task {
    private final String username;
    private final String password;

    public IniciarSesion(String username, String password) {
        this.username = username;
        this.password = password;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(HomePage.BTN_LOGIN),
                WaitUntil.the(HomePage.TXT_LOGIN_USERNAME, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(username).into(HomePage.TXT_LOGIN_USERNAME),
                Enter.theValue(password).into(HomePage.TXT_LOGIN_PASSWORD),
                Click.on(HomePage.BTN_LOGIN_INGRESAR),
                WaitUntil.the(HomePage.LBL_NOMBRE_USUARIO, isVisible()).forNoMoreThan(15).seconds()
        );
    }

    public static Performable withData(String username, String password) {
        return new IniciarSesion(username, password);
    }
}