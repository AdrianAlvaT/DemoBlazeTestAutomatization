package com.nttdata.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.By;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class CerrarMensajeCompra implements Task {

    private static final By BOTON_OK = By.xpath("//button[text()='OK']");

    public static CerrarMensajeCompra ahora() {
        return instrumented(CerrarMensajeCompra.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(BOTON_OK, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(BOTON_OK)
        );
    }
}
