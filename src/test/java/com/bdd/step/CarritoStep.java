package com.bdd.step;

import com.bdd.view.CarritoView;
import com.mobile.Util;
import net.thucydides.core.annotations.Step;
import org.junit.Assert;

/**
 * @author Sergio Ramos
 */
public class CarritoStep {

    private CarritoView carritoView() {
        return new CarritoView();
    }

    @Step
    public void validarCargaProductos() {
        Assert.assertTrue("No cargaron los productos correctamente", carritoView().validarProductosEnGaleria());
        Util.logger(this.getClass()).info("Productos cargados correctamente en la galería");
        Util.takeScreenShoot();
    }

    @Step
    public void agregarProductoAlCarrito(String producto, int unidades) {
        carritoView().agregarProducto(producto, unidades);
        Util.logger(this.getClass()).info("Producto agregado: " + producto + " - Cantidad: " + unidades);
        Util.takeScreenShoot();
    }

    @Step
    public void validarCarritoActualizado(int cantidadEsperada) {
        int cantidadActual = carritoView().obtenerCantidadProductosEnCarrito();
        Assert.assertEquals("La cantidad del carrito no es correcta", cantidadEsperada, cantidadActual);
        Util.logger(this.getClass()).info("Carrito validado correctamente");
        Util.takeScreenShoot();
    }
}

