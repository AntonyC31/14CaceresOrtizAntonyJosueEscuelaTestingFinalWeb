package stepdefinitions;

import io.cucumber.java.es.*;
import net.serenitybdd.annotations.Steps;
import steps.SauceSteps;

public class SauceStepDefinitions {

    @Steps
    SauceSteps sauceSteps;

    @Dado("que el usuario abre la página de SauceDemo")
    public void abrirPagina() {
        sauceSteps.abrirSauceDemo();
    }

    @Cuando("el usuario ingresa credenciales válidas")
    public void loginValido() {
        sauceSteps.loginValido();
    }

    @Cuando("el usuario ingresa un usuario bloqueado")
    public void loginBloqueado() {
        sauceSteps.loginUsuarioBloqueado();
    }

    @Cuando("el usuario ingresa contraseña incorrecta")
    public void loginIncorrecto() {
        sauceSteps.loginPasswordIncorrecto();
    }

    @Entonces("debería visualizar el logo {string}")
    public void validarLogin(String texto) {
        sauceSteps.validarLoginExitoso(texto);
    }

    @Entonces("debería visualizar mensaje de usuario bloqueado")
    public void validarBloqueado() {
        sauceSteps.validarMensajeError("Sorry, this user has been locked out.");
    }

    @Entonces("debería visualizar mensaje de credenciales inválidas")
    public void validarCredenciales() {
        sauceSteps.validarMensajeError("Username and password do not match any user");
    }
}