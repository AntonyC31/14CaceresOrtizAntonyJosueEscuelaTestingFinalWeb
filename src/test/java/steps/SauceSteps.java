package steps;

import net.serenitybdd.annotations.Step;
import net.thucydides.core.util.EnvironmentVariables;
import net.thucydides.core.environment.SystemEnvironmentVariables;
import page.SaucePage;

public class SauceSteps {

    SaucePage saucePage;
    EnvironmentVariables environmentVariables = SystemEnvironmentVariables.createEnvironmentVariables();

    @Step
    public void abrirSauceDemo() {
        saucePage.open();
    }

    @Step("Login con credenciales válidas")
    public void loginValido() {
        String user = environmentVariables.getProperty("saucedemo.standardUser");
        String pass = environmentVariables.getProperty("saucedemo.password");

        saucePage.enterUsername(user);
        saucePage.enterPassword(pass);
        saucePage.clickLogin();
    }

    @Step("Login con usuario bloqueado")
    public void loginUsuarioBloqueado() {
        String user = environmentVariables.getProperty("saucedemo.lockedUser");
        String pass = environmentVariables.getProperty("saucedemo.password");

        saucePage.enterUsername(user);
        saucePage.enterPassword(pass);
        saucePage.clickLogin();
    }

    @Step("Login con contraseña incorrecta")
    public void loginPasswordIncorrecto() {
        String user = environmentVariables.getProperty("saucedemo.standardUser");
        String pass = environmentVariables.getProperty("saucedemo.wrongPassword");

        saucePage.enterUsername(user);
        saucePage.enterPassword(pass);
        saucePage.clickLogin();
    }

    public void validarLoginExitoso(String texto) {
        saucePage.validarLoginExitoso(texto);
    }

    public void validarMensajeError(String mensaje) {
        saucePage.validarMensajeError(mensaje);
    }
}