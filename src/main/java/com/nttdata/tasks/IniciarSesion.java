package com.nttdata.tasks;

import com.nttdata.pages.LoginPage;
import com.nttdata.pages.ProductosPage;
import com.nttdata.pages.RegisterPage;
import lombok.AllArgsConstructor;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.openqa.selenium.*;

import static net.serenitybdd.screenplay.waits.WaitUntil.the;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

@AllArgsConstructor
public class IniciarSesion implements Task {

    private final String username;
    private final String contrasenia;

    @Override
    public <T extends Actor> void performAs(T actor) {
        // Esperar a que desaparezca el modal de login
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.invisibilityOfElementLocated(By.id("logInModal")));

        actor.attemptsTo(
                Click.on(LoginPage.BTN_ABRIR_MODAL),
                the(LoginPage.INP_USERNAME, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(username).into(LoginPage.INP_USERNAME),
                Enter.theValue(contrasenia).into(LoginPage.INP_CONTRASENIA),
                Click.on(LoginPage.BTN_LOGIN),
                WaitUntil.the(ProductosPage.CONTENEDOR_PRODUCTOS, isVisible())
                        .forNoMoreThan(15).seconds()
        );
    }

    public static Performable withData(String username, String contrasenia){
        return new IniciarSesion(username, contrasenia);
    }

}
