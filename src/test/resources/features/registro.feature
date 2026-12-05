@registro
Feature: Registro de clientes en ParaBank

  @smoke @regresion
  Scenario: Registro exitoso de un cliente nuevo
    Given que Ana está en la página principal de ParaBank
    When elige la opción de registrarse
    And se registra con los siguientes datos:
      | nombre       | Ana             |
      | apellido     | Torres          |
      | direccion    | Av. Siempre 123 |
      | ciudad       | Lima            |
      | estado       | Lima            |
      | codigoPostal | 15001           |
      | telefono     | 999888777       |
      | ssn          | 123456789       |
      | clave        | Clave123        |
      | confirmacion | Clave123        |
    Then debería ver el título de bienvenida con su usuario
    And debería ver el mensaje de registro "Your account was created successfully. You are now logged in."

  @validaciones
  Scenario Outline: Validaciones del formulario de registro
    Given que Ana está en la página principal de ParaBank
    When elige la opción de registrarse
    And se registra con los siguientes datos:
      | nombre       | <nombre>       |
      | apellido     | Torres         |
      | direccion    | Av. Siempre 123|
      | ciudad       | Lima           |
      | estado       | Lima           |
      | codigoPostal | 15001          |
      | telefono     | 999888777      |
      | ssn          | <ssn>          |
      | clave        | Clave123       |
      | confirmacion | <confirmacion> |
    Then debería ver el error "<error>" en el campo "<campo>"

    Examples:
      | nombre | ssn       | confirmacion | campo        | error                               |
      |        | 123456789 | Clave123     | nombre       | First name is required.             |
      | Ana    |           | Clave123     | ssn          | Social Security Number is required. |
      | Ana    | 123456789 | OtraClave    | confirmacion | Passwords did not match.            |
