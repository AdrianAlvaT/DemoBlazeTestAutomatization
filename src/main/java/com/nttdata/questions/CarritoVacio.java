package com.nttdata.questions;

import lombok.AllArgsConstructor;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

@AllArgsConstructor
public class CarritoVacio implements Question<Boolean> {

    public static CarritoVacio es() {
        return new CarritoVacio();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        By filasCarrito = By.xpath("//tr[@class='success']");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));


        boolean vacio = wait.until((ExpectedCondition<Boolean>) d -> {
            List<?> filas = d.findElements(filasCarrito);
            return filas.isEmpty();
        });
        // Si no hay filas en el carrito, está vacío
        return vacio;
    }
}
