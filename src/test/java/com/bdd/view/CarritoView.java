package com.bdd.view;

import com.mobile.MobileBase;
import com.mobile.Util;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
import java.util.logging.Level;

/**
 * @author Srgio Ramos
 */
public class CarritoView extends MobileBase {

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc=\"products screen\"]")
    @iOSXCUITFindBy(accessibility = "//")
    private MobileElement lblProductos;

    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='store item text' and @text='Sauce Labs Backpack']")
    @iOSXCUITFindBy(accessibility = "//")
    private MobileElement lblBackpack;

    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='store item text' and @text='Sauce Labs Bike Light']")
    @iOSXCUITFindBy(accessibility = "//")
    private MobileElement lblBikeLight;

    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='store item text' and @text='Sauce Labs Bolt T-Shirt']")
    @iOSXCUITFindBy(accessibility = "//")
    private MobileElement lblBoltShirt;

    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='store item text' and @text='Sauce Labs Fleece Jacket']")
    @iOSXCUITFindBy(accessibility = "//")
    private MobileElement lblFleece;

    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='store item text' and @text='Sauce Labs Onesie']")
    @iOSXCUITFindBy(accessibility = "//")
    private MobileElement lblOnesie;

    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='store item text' and @text='Test.allTheThings() T-Shirt']")
    @iOSXCUITFindBy(accessibility = "//")
    private MobileElement lblTestShirt;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc=\"counter plus button\"]/android.widget.ImageView")
    @iOSXCUITFindBy(xpath = "//")
    private MobileElement btnAgregarProducto;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc=\"Add To Cart button\"]")
    @iOSXCUITFindBy(xpath = "//")
    private MobileElement btnComprar;

    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc=\"total number\"]")
    @iOSXCUITFindBy(xpath = "//")
    private MobileElement lblContadorCarrito;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc=\"cart badge\"]/android.widget.ImageView")
    @iOSXCUITFindBy(accessibility = "//")
    private MobileElement btnCarrito;


    public boolean validarProductosEnGaleria() {
        explicitWaiting(5000, driver -> ExpectedConditions.visibilityOf(lblProductos));
        Util.logger(this.getClass()).log(Level.INFO, "Validando carga de productos");
        Util.takeScreenShoot();

        return lblProductos.isDisplayed();
    }

    public void agregarProducto(String producto, int unidades) {

        MobileElement productoSeleccionado = obtenerProducto(producto);
        explicitWaiting(5000, driver -> ExpectedConditions.visibilityOf(productoSeleccionado));
        clickElement(productoSeleccionado);
        Util.logger(this.getClass()).info("Producto seleccionado: " + producto);

        for (int i = 1; i < unidades; i++) {
            explicitWaiting(5000, driver -> ExpectedConditions.elementToBeClickable(btnAgregarProducto));
            clickElement(btnAgregarProducto);
        }

        explicitWaiting(5000, driver -> ExpectedConditions.elementToBeClickable(btnComprar));
        clickElement(btnComprar);
        Util.logger(this.getClass()).info("Producto agregado al carrito");
    }


    public int obtenerCantidadProductosEnCarrito() {
        clickElement(btnCarrito);
        explicitWaiting(5000, driver -> ExpectedConditions.visibilityOf(lblContadorCarrito));
        String cantidad = lblContadorCarrito.getText().replace(" items", "").replace(" item", "").trim();
        return Integer.parseInt(cantidad);
    }

    private MobileElement obtenerProducto(String producto) {

        switch (producto) {

            case "Sauce Labs Backpack":
                return lblBackpack;

            case "Sauce Labs Bike Light":
                return lblBikeLight;

            case "Sauce Labs Bolt - T-Shirt":
                return lblBoltShirt;

            case "Sauce Labs Fleece Jacket":
                return lblFleece;

            case "Sauce Labs Onesie":
                return lblOnesie;

            case "Test.allTheThings() T-Shirt":
                return lblTestShirt;

            default:
                throw new RuntimeException("Producto no encontrado: " + producto);
        }
    }
}

