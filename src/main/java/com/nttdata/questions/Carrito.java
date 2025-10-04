package com.nttdata.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import org.openqa.selenium.By;
import net.serenitybdd.screenplay.questions.Visibility;

public class Carrito implements Question<Boolean> {

    private static final By FILAS_PRODUCTOS = By.xpath("//tr[@class='success']");

    public static Question<Boolean> estaVacio() {
        return new Carrito();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        // Si no hay filas en el carrito, está vacío
        return !Visibility.of(FILAS_PRODUCTOS).answeredBy(actor);
    }
}