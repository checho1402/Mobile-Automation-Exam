package com.bdd.view;

import com.mobile.MobileBase;
import com.mobile.Util;
import io.appium.java_client.MobileElement;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.logging.Level;



/**
 * @author Karla Ccallo
 */
public class LoginView extends MobileBase {

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc='open menu']/android.widget.ImageView")
    @iOSXCUITFindBy(accessibility = "tab bar option menu")
    private MobileElement btnMenu;

    @AndroidFindBy(accessibility = "Username input field")
    @iOSXCUITFindBy(accessibility = "Username input field")
    private MobileElement txtUserName;

    @AndroidFindBy(accessibility = "Password input field")
    @iOSXCUITFindBy(accessibility = "Password input field")
    private MobileElement txtPass;

    @AndroidFindBy(accessibility = "Login button")
    @iOSXCUITFindBy(accessibility = "Login button")
    private MobileElement btnLogin;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc=\"Username-error-message\"]/android.widget.TextView")
    @iOSXCUITFindBy(xpath = "//")
    private MobileElement msgErrorUserName;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Sorry, this user has been locked out.\"]\n")
    @iOSXCUITFindBy(xpath = "//")
    private MobileElement msgBloquedUserName;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"alice@example.com (locked out)\"]")
    @iOSXCUITFindBy(xpath = "//")
    private MobileElement BloquedUser;

    public void seleccionarOpcionMenu(String sMenu) {
        explicitWaiting(5000, driver -> ExpectedConditions.visibilityOf(btnMenu));
        Util.takeScreenShoot();
        clickElement(waitUntilVisibilityElement(10, btnMenu));
        Util.takeScreenShoot();
        String sXpath = "//android.widget.TextView[@text='%s']";
        MobileElement option = getMobileElementByXPath(String.format(sXpath, sMenu));
        clickElement(option);
    }

    public boolean validarPantalla(String sTitulo) {
        String sXPath = "//android.widget.TextView[@text='%s']";
        return isObjectVisibleBySeconds(getMobileElementByXPath(String.format(sXPath, sTitulo)), 4);
    }

    public void typeUserName(String email) {
        explicitWaiting(4000, driver -> ExpectedConditions.visibilityOf(txtUserName));
        Util.logger(this.getClass()).log(Level.WARNING, "Ingresando email: " + email);
        sendKey(txtUserName,email);
    }

    public void typePassword(String password) {
        explicitWaiting(2000, driver -> ExpectedConditions.visibilityOf(txtPass));
        Util.logger(this.getClass()).log(Level.WARNING, "Ingresando password: " + password);
        sendKey(txtPass,password);
        String sXPath = "//android.widget.TextView[@text='%s']";
        MobileElement elementTitleLogin = getMobileElementByXPath(String.format(sXPath, "Login"));
        clickElement(elementTitleLogin);
    }

    public void clicBotonLogin() {
        explicitWaiting(2000, driver -> ExpectedConditions.elementToBeClickable(btnLogin));
        Util.logger(this.getClass()).log(Level.WARNING, "clic Login");
        Util.takeScreenShoot();
        clickElement(btnLogin);
    }

    public boolean validarAlerta(String mensajeEsperado) {
        explicitWaiting(3000, driver -> ExpectedConditions.visibilityOf(msgErrorUserName));
        Util.logger(this.getClass()).log(Level.WARNING, "validando si existe mensaje de errir: "+ mensajeEsperado);
        Util.takeScreenShoot();
        return getText(msgErrorUserName).equals(mensajeEsperado);
    }

    public boolean validarBloqueo(String mensajeBloqueo) {
        explicitWaiting(3000, driver -> ExpectedConditions.visibilityOf(msgBloquedUserName));
        Util.logger(this.getClass()).log(Level.WARNING, "validando si existe mensaje de errir: "+ mensajeBloqueo);
        Util.takeScreenShoot();
        return getText(msgBloquedUserName).equals(mensajeBloqueo);
    }

    public void clicBotonBloqueo() {
        explicitWaiting(2000, driver -> ExpectedConditions.elementToBeClickable(BloquedUser));
        Util.logger(this.getClass()).log(Level.WARNING, "clic Bloqued User");
        Util.takeScreenShoot();
        clickElement(BloquedUser);
    }
}
