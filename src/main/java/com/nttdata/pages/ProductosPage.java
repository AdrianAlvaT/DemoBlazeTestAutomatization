package com.nttdata.pages;

import net.serenitybdd.screenplay.targets.Target;

public class ProductosPage {
    public static final Target CONTENEDOR_PRODUCTOS = Target.the("contenedor de productos")
            .locatedBy("//div[@id='tbodyid']");

    public static final Target PRIMER_PRODUCTO = Target.the("Primer producto Samsung galaxy s6")
            .locatedBy("//a[contains(text(),'Samsung galaxy s6')]");

    public static final Target BTN_AGREGAR_CARRITO = Target.the("botón agregar al carrito")
            .locatedBy("//a[contains(text(),'Add to cart')]");
}