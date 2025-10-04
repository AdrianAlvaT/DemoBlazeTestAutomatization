package com.nttdata.pages;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CarritoPage {
    public static final Target BTN_CARRITO = Target.the("botón carrito")
            .located(By.id("cartur"));
}