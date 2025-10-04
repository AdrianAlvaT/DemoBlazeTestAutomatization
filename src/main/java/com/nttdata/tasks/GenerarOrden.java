package com.nttdata.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import static com.nttdata.pages.OrdenPage.*;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class GenerarOrden implements Task {

    private final String nombre, pais, ciudad, tarjeta, mes, anio;

    public GenerarOrden(String nombre, String pais, String ciudad, String tarjeta, String mes, String anio) {
        this.nombre = nombre;
        this.pais = pais;
        this.ciudad = ciudad;
        this.tarjeta = tarjeta;
        this.mes = mes;
        this.anio = anio;
    }

    public static GenerarOrden deCompra(String nombre, String pais, String ciudad, String tarjeta, String mes, String anio) {
        return instrumented(GenerarOrden.class, nombre, pais, ciudad, tarjeta, mes, anio);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(BTN_PLACE_ORDER),
                Enter.theValue(nombre).into(INPUT_NAME),
                Enter.theValue(pais).into(INPUT_COUNTRY),
                Enter.theValue(ciudad).into(INPUT_CITY),
                Enter.theValue(tarjeta).into(INPUT_CARD),
                Enter.theValue(mes).into(INPUT_MONTH),
                Enter.theValue(anio).into(INPUT_YEAR),
                Click.on(BTN_PURCHASE)
        );
    }
}