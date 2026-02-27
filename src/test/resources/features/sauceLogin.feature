# language: es
@regresion @saucedemo
Característica: Validación del login en SauceDemo

  Background:
  Dado que el usuario abre la página de SauceDemo

  @happyPath @loginExitoso
  Escenario: Login exitoso con usuario estándar
    Cuando el usuario ingresa credenciales válidas
    Entonces debería visualizar el logo "Swag Labs"

  @unhappyPath @usuarioBloqueado
  Escenario: Login con usuario bloqueado
    Cuando el usuario ingresa un usuario bloqueado
    Entonces debería visualizar mensaje de usuario bloqueado

  @unhappyPath @passwordIncorrecto
  Escenario: Login con contraseña incorrecta
    Cuando el usuario ingresa contraseña incorrecta
    Entonces debería visualizar mensaje de credenciales inválidas

  @unhappyPath @usuarioVacio
  Escenario: Login sin usuario
    Cuando el usuario deja el campo usuario vacío
    Entonces debería visualizar mensaje de usuario requerido

  @unhappyPath @passwordVacio
  Escenario: Login sin contraseña
    Cuando el usuario deja el campo contraseña vacío
    Entonces debería visualizar mensaje de contraseña requerida