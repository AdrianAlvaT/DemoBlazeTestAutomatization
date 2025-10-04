package com.nttdata.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static com.nttdata.pages.CarritoPage.*;
import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import org.openqa.selenium.By;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class IrAlCarrito implements Task {

    private static final By LINK_CART = By.id("cartur");

    public static IrAlCarrito deCompras() {
        return instrumented(IrAlCarrito.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(LINK_CART, isVisible()).forNoMoreThan(15).seconds(),
                Click.on(LINK_CART)
        );
    }
}