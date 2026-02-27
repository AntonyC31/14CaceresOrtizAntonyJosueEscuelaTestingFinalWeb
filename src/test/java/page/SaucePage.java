package page;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;

@DefaultUrl("https://www.saucedemo.com")
public class SaucePage extends PageObject {

    @FindBy(id = "user-name")
    WebElementFacade username;

    @FindBy(id = "password")
    WebElementFacade password;

    @FindBy(id = "login-button")
    WebElementFacade loginButton;

    @FindBy(css = ".app_logo")
    WebElementFacade logo;

    @FindBy(css = "[data-test='error']")
    WebElementFacade errorMessage;

    public void enterUsername(String user) {
        username.type(user);
    }

    public void enterPassword(String pass) {
        password.type(pass);
    }

    public void clickLogin() {
        loginButton.click();
    }

    public void validarLoginExitoso(String texto) {
        logo.shouldContainText(texto);
    }

    public void validarMensajeError(String mensaje) {
        errorMessage.shouldContainText(mensaje);
    }
}