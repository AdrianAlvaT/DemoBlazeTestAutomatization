package com.nttdata.tasks;

import com.nttdata.pages.ProductosPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AgregarProducto implements Task {

    public static AgregarProducto alCarrito() {
        return instrumented(AgregarProducto.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Esperar que el botón 'Add to cart' sea visible
        actor.attemptsTo(
                WaitUntil.the(ProductosPage.BTN_AGREGAR_CARRITO, isVisible())
                        .forNoMoreThan(10).seconds()
        );

        try {
            WebElement botonAgregar = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//a[contains(text(),'Add to cart')]"))
            );
            botonAgregar.click();
            System.out.println("✅ Click en 'Add to cart' realizado.");

            // Esperar y aceptar la alerta "Product added."
            wait.until(ExpectedConditions.alertIsPresent());
            Alert alerta = driver.switchTo().alert();
            System.out.println("ℹ️ Texto del alert: " + alerta.getText());
            alerta.accept();
            System.out.println("✅ Alerta aceptada correctamente.");

        } catch (TimeoutException e) {
            throw new AssertionError("❌ No apareció la alerta 'Product added.' después de agregar al carrito.");
        }
    }
}