Feature: Crear Usuario y login en Contact List

  # Gestion de Usuarios
  @CrearUsuario
  Scenario: Usuario se registra exitosamente
    Given que Usuario abre la aplicacion Contact List
    When Doy clic en boton Sign up
    Then ingresamos los datos del usuario
      | Monica          |
      | Toby             |
      | Monica@test.com |
      | Test123!          |
    And Se visualiza el modulo Contact List

  @Registrofallidoporcontraseñainvalida
  Scenario: Registro fallido por contrasena invalida
    Given que Usuario abre la aplicacion Contact List
    When Doy clic en boton Sign up
    Then ingresamos los datos del usuario
      | Luna           |
      | Toby           |
      | luna@gmail.com |
      | Test123          |
    And Se visualiza el mensaje de error por registro incorrecto

  @IniciarSesion
  Scenario: Iniciar sesion con usuario registrado
    Given que Usuario abre la aplicacion Contact List
    When Ingresamos usuario y contrasena
      | Monica@test.com |
      | Test123!         |
    And Se visualiza el modulo Contact List

  @IniciarSesionusuarionoexiste
  Scenario: Iniciar sesion usuario no existe
    Given que Usuario abre la aplicacion Contact List
    When Ingresamos usuario y contrasena
      | lucas@test.com |
      | Test123!         |
    And se visualiza el mensaje de error por acceso incorrecto

# Gestion de contactos
  @Agregarcontactonuevo
  Scenario: Agregar contacto nuevo
    Given que Usuario abre la aplicacion Contact List
    When Ingresamos usuario y contrasena
      | Monica@test.com |
      | Test123!         |
    Then Se visualiza el modulo Contact List
    And El usuario hace clic en el boton Add a New Contact
    And se visualiza el módulo Add Contact
    And ingresamos los datos del contacto
      | Sergio                 |
      | Perez                 |
      | 1990-05-10            |
      | Sergio@test.com       |
      | 3001234567            |
      | Calle 125             |
      | Calle 126             |
      | Bogota                |
      | Cundinamarca          |
      | 110111                |
      | Colombia              |
    Then se visualizan los contactos anadidos en la lista
      | Name        | Birthdate   | Email             | Phone      | Address       | City     | Country   |
      | Sergio Perez | 1990-05-10  | Sergio@gmail.com  | 3001234567 | Calle 125     | Bogota   | Colombia  |

  @Agregarcontactonuevocamposvacios
  Scenario: Validación al intentar añadir contacto con campos vacíos
    Given que Usuario abre la aplicacion Contact List
    When Ingresamos usuario y contrasena
      | Monica@test.com |
      | Test123!         |
    Then Se visualiza el modulo Contact List
    And El usuario hace clic en el boton Add a New Contact
    And se visualiza el módulo Add Contact
    And ingresamos los datos del contacto
      |                       |
      |                       |
      | 1990-05-10            |
      | toby.perez@test.com |
      | 3001234567            |
      | Calle 123             |
      | Calle 124             |
      | Bogota                |
      | Cundinamarca          |
      | 110111                |
      | Colombia              |
    Then debería visualizarse el mensaje de error

  @Consultarcontacto
  Scenario: Consultar contacto
    Given que Usuario abre la aplicacion Contact List
    When Ingresamos usuario y contrasena
      | Monica@test.com |
      | Test123!         |
    Then Se visualiza el modulo Contact List
    And se visualizan los contactos anadidos en la lista
      | Name         | Birthdate    | Email           | Phone      | Address                | City                       | Country   |
      | Sergio Perez | 1990-05-10  | sergio@test.com  | 3001234567 | Calle 125 Calle 126    | Bogota Cundinamarca 110111 | Colombia  |


