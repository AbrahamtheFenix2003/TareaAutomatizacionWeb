package org.example.stepDefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.Tasks.AgregarAlCarrito;
import org.example.Tasks.IniciarSesion;
import org.example.Tasks.SeleccionarProducto;
import org.example.Tasks.VisualizarCarrito;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class LoginCarritoStepDefinition {

    @When("inicia sesion con usuario {string} y contrasenia {string}")
    public void iniciaSesionConUsuarioYContrasenia(String usuario, String password) {
        theActorInTheSpotlight().attemptsTo(IniciarSesion.withData(usuario, password));
    }

    @And("selecciona el producto {string}")
    public void seleccionaElProducto(String producto) {
        theActorInTheSpotlight().attemptsTo(SeleccionarProducto.withName(producto));
    }

    @And("agrega el producto al carrito")
    public void agregaElProductoAlCarrito() {
        theActorInTheSpotlight().attemptsTo(AgregarAlCarrito.now());
    }

    @Then("visualiza el carrito con el producto {string}")
    public void visualizaElCarritoConElProducto(String producto) {
        theActorInTheSpotlight().attemptsTo(VisualizarCarrito.yVerProducto(producto));
    }
}