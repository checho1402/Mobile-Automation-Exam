package com.bdd.glue;

import com.bdd.step.CarritoStep;
import com.mobile.ManageScenario;
import com.mobile.MobileDriverManager;
import com.mobile.Util;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.es.*;
import net.thucydides.core.annotations.Steps;
import org.junit.AfterClass;

import java.util.logging.Level;

/**
 * @author Sergio Ramos
 */
public class CarritoGlue {

    @Steps
    private CarritoStep carritoStep;

    private Scenario scenario;
    private static int cantidadAcumulada = 0;

    @Before
    public void beforeScenario(Scenario scenario) {
        this.scenario = scenario;
        ManageScenario.setScenario(this.scenario);
    }

    @After
    public void afterScenario() {
        if(this.scenario.isFailed()) {
            Util.takeScreenShoot();
        }
        //MobileDriverManager.quitDriver();
    }

    @AfterClass
    public static void cerrarDriver() {
        MobileDriverManager.quitDriver();
    }

    @Dado("^estoy en la aplicación de SauceLabs$")
    public void estoyEnLaAplicacion() {
        MobileDriverManager.setMobileDriver();
        Util.logger(this.getClass()).log(Level.INFO, "Aplicación iniciada correctamente");
    }

    @Y("valido que carguen correctamente los productos en la galeria")
    public void validoCargaProductos() {
        carritoStep.validarCargaProductos();
    }

    @Cuando("agrego {int} del siguiente producto {string}")
    public void agregoProductoAlCarrito(int unidades, String producto) {
        carritoStep.agregarProductoAlCarrito(producto, unidades);
    }

    @Entonces("valido el carrito de compra actualice correctamente {int} productos")
    public void validoCarritoActualizado(int cantidad)
    {
        cantidadAcumulada += cantidad;
        carritoStep.validarCarritoActualizado(cantidad);
    }

}
