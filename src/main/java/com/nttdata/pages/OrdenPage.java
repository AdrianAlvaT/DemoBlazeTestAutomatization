package com.nttdata.pages;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class OrdenPage {
    public static final Target BTN_PLACE_ORDER = Target.the("botón place order")
            .located(By.xpath("//button[contains(text(),'Place Order')]"));

    public static final Target INPUT_NAME = Target.the("campo nombre").located(By.id("name"));
    public static final Target INPUT_COUNTRY = Target.the("campo país").located(By.id("country"));
    public static final Target INPUT_CITY = Target.the("campo ciudad").located(By.id("city"));
    public static final Target INPUT_CARD = Target.the("campo tarjeta").located(By.id("card"));
    public static final Target INPUT_MONTH = Target.the("campo mes").located(By.id("month"));
    public static final Target INPUT_YEAR = Target.the("campo año").located(By.id("year"));
    public static final Target BTN_PURCHASE = Target.the("botón purchase").located(By.xpath("//button[text()='Purchase']"));
}