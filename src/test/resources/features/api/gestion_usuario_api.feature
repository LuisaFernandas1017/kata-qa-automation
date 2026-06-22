Feature: Gestión de usuarios y contactos vía API

  @CrearUsuarioExitoso
  Scenario: Usuario se registra exitosamente con la api
    When envio la solicitud POST a "/users" con:
      | firstName | lastName | email             | password |
      | Martina   | Toby     | martina@test.com | Test123!  |
    Then la respuesta debe tener codigo 201
    And el campo "user.email" debe ser "martina@test.com"

  @RegistroFallidoPasswordInvalida
  Scenario: Registro fallido por contraseña inválida con la api
    When envio la solicitud POST a "/users" con:
      | firstName | lastName | email          | password |
      | Luna      | Toby     | luna@test.com  | Test1    |
    Then la respuesta debe tener codigo 400
    And el mensaje debe contener "User validation failed"

  @LoginUsuarioExistente
  Scenario: Login exitoso de usuario existente con la api
    When envio la solicitud POST a "/users/login" con:
      | email             | password |
      | martina@test.com   | Test123!  |
    Then la respuesta debe tener codigo 200

  @LoginUsuarioNoExiste
  Scenario: Login fallido de usuario no existente con la api
    When envio la solicitud POST a "/users/login" con:
      | email             | password |
      | lucas@test.com    | Test123!  |
    Then la respuesta debe tener codigo 401

  @CrearContactoExitoso
  Scenario: Crear contacto exitoso con la api
    Given que el usuario está autenticado con un token válido
    When envio la solicitud POST a "/contacts" con:
      | firstName | lastName | birthdate   | email                | phone       | street1   | street2   | city   | stateProvince | postalCode | country   |
      | Mario     | Perez    | 1990-05-10  | mario.perez@gmail.com| 3001234567  | Calle 123 | Calle 124 | Bogota | Cundinamarca  | 110111     | Colombia  |
    Then la respuesta debe tener codigo 201
    And el campo "firstName" debe ser "Mario"
    And el campo "lastName" debe ser "Perez"

  @CrearContactoFallidoCamposVacios
  Scenario: Crear contacto fallido por campos vacíos con la api
    Given que el usuario está autenticado con un token válido
    When envio la solicitud POST a "/contacts" con:
      | firstName | lastName | email                |
      |           |          | mario.perez@gmail.com|
    Then la respuesta debe tener codigo 400
    And el mensaje debe contener "Contact validation failed"

  @ConsultarListaContactos
  Scenario: Consultar lista de contactos con la api
    Given que el usuario está autenticado con un token válido
    When envio la solicitud GET a "/contacts"
    Then la respuesta debe tener codigo 200

  @ConsultarContactoPorId
  Scenario: Consultar contacto por ID con la api
    Given que el usuario está autenticado con un token válido
    When envio la solicitud GET a "/contacts/{id}" con un id válido
    Then la respuesta debe tener codigo 200

  @ActualizarContacto
  Scenario: Actualizar contacto existente con la api
    Given que el usuario está autenticado con un token válido
    When envio la solicitud PUT a "/contacts/{id}" con un id válido y:
      | firstName | lastName            |
      | Mario     | Perez Actualizado   |
    Then la respuesta debe tener codigo 200

  @EliminarContactoExitoso
  Scenario: Eliminar contacto existente con la api
    Given que el usuario está autenticado con un token válido
    When envio la solicitud DELETE a "/contacts/{id}" con:
      | id                  |
      | 60d0fe4f5311236168a109ca |
    Then la respuesta debe tener codigo 204

  @EliminarContactoInexistente
  Scenario: Eliminar contacto inexistente con la api
    Given que el usuario está autenticado con un token válido
    When envio la solicitud DELETE a "/contacts/{id}" con:
      | id                  |
      | 60d0fe4f5311236168a109ca |
    Then la respuesta debe tener codigo 404