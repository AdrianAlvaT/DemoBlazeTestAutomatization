package com.nttdata.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import org.openqa.selenium.By;
import net.serenitybdd.screenplay.questions.TextContent;

public class MensajeDeCompras implements Question<String> {

    private static final By MENSAJE_CONFIRMACION = By.xpath("//h2[contains(text(),'Thank you for your purchase!')]");

    public static Question<String> es() {
        return new MensajeDeCompras();
    }

    @Override
    public String answeredBy(Actor actor) {
        return TextContent.of(MENSAJE_CONFIRMACION).answeredBy(actor).trim();
    }
}