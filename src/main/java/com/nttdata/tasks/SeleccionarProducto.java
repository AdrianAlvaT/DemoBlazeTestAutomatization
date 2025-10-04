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

public class SeleccionarProducto implements Task {

    public static SeleccionarProducto samsungGalaxyS6() {
        return instrumented(SeleccionarProducto.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();

        // Esperar a que el contenedor de productos esté visible
        actor.attemptsTo(
                WaitUntil.the(ProductosPage.CONTENEDOR_PRODUCTOS, isVisible())
                        .forNoMoreThan(30).seconds()
        );

        // Usar WebDriverWait nativo para asegurar que el producto existe en el DOM
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        By samsungLocator = By.xpath("//div[@id='tbodyid']//a[contains(text(),'Samsung galaxy s6')]");

        WebElement samsung = wait.until(ExpectedConditions.presenceOfElementLocated(samsungLocator));
        wait.until(ExpectedConditions.visibilityOf(samsung));

        // Hacer scroll hasta el elemento antes de clic
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", samsung);

        // Intentar click de manera segura (controlando stale)
        for (int i = 0; i < 5; i++) {
            try {
                samsung.click();
                System.out.println("✅ Producto 'Samsung galaxy s6' seleccionado correctamente.");
                return;
            } catch (StaleElementReferenceException e) {
                System.out.println("⚠️ DOM regenerado, buscando elemento nuevamente... intento " + (i + 1));
                samsung = wait.until(ExpectedConditions.presenceOfElementLocated(samsungLocator));
            }
        }

        throw new AssertionError("❌ No se pudo hacer clic en 'Samsung galaxy s6' después de varios intentos.");
    }
}
