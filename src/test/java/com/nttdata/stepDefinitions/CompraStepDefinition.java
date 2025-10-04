package com.nttdata.stepDefinitions;

import com.nttdata.questions.Carrito;
import com.nttdata.questions.CarritoVacio;
import com.nttdata.questions.MensajeDeCompras;
import com.nttdata.tasks.*;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.es.*;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.WebDriver;

import static org.hamcrest.CoreMatchers.is;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;

public class CompraStepDefinition {

    WebDriver hisBrowser;

    private Actor usuario = Actor.named("Usuario");

    @Given("que el usuario inicia sesión en DemoBlaze")
    public void iniciarSesion() {
        usuario.can(BrowseTheWeb.with(hisBrowser));
        usuario.wasAbleTo(
                NavegarA.theHomePage(),
                IniciarSesion.withData("admin", "admin")
        );
    }

    @When("selecciona un producto y lo agrega al carrito")
    public void agregarProductoAlCarrito() {
        usuario.attemptsTo(
                SeleccionarProducto.samsungGalaxyS6(),
                AgregarProducto.alCarrito()
        );
    }

    @And("realiza la orden de compra llenando el formulario")
    public void realizarOrdenDeCompra() {
        usuario.attemptsTo(
                IrAlCarrito.deCompras(),
                GenerarOrden.deCompra("Adrian", "Peru", "Lima", "123456789", "12", "2025")
        );
    }

    @Then("debería ver el mensaje de confirmación {string}")
    public void verificarMensaje(String mensajeEsperado) {
        usuario.should(
                seeThat(MensajeDeCompras.es(), containsString(mensajeEsperado))
        );
    }

    @And("el carrito debería estar vacío")
    public void verificarCarritoVacio() {
        usuario.attemptsTo(
                CerrarMensajeCompra.ahora(),
                IrAlCarrito.deCompras()
        );
        usuario.should(
                seeThat("carrito", CarritoVacio.es(), is(true))
        );
    }
}