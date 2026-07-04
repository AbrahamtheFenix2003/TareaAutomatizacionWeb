package org.example.stepDefinition;

import org.example.Pages.HomePage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import org.example.Tasks.NavigateTo;
import org.example.Tasks.RegistrarUsuario;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class RegistrarUsuarioStepDefinition {
    //@Given("el {actor} esta en la pagina de inicio")

    @Given("el {actor} esta en la pagina de inicio")
    public void elUsuarioEstaEnLaPaginaDeInicio(Actor actor) {
        // Write code here that turns the phrase above into concrete actions
        actor.attemptsTo(NavigateTo.theHomePage());
       // throw new PendingException(); hace que el test falle
    }


    @When("se registra con un nombre de usuario {string} y contrasenia {string}")
    public void seRegistraConUnNombreDeUsuarioYContrasenia(String usuario, String password) {
        theActorInTheSpotlight().attemptsTo(RegistrarUsuario.withData(usuario, password));
    }
    //public void seRegistraConUnNombreDeUsuarioYContraseña(String arg0, String arg1) {
    // Write code here that turns the phrase above into concrete actions
    // throw new PendingException();
    //}

    @Then("se realiza el registro de manera exitosa")
    public void seRealizaElRegistroDeManeraExitosa() {

        // Write code here that turns the phrase above into concrete actions
        //throw new PendingException();
    }


}