@pagos
Feature: Pago de servicios (Bill Pay)

  Background:
    Given que Ana es un cliente registrado en ParaBank

  @smoke @regresion
  Scenario Outline: Pago exitoso de un servicio
    When paga el siguiente servicio:
      | nombre       | <beneficiario>     |
      | direccion    | Av. Los Olivos 123 |
      | ciudad       | Lima               |
      | estado       | Lima               |
      | codigoPostal | 15001              |
      | telefono     | 999888777          |
      | cuenta       | 12345678           |
      | verificacion | 12345678           |
      | monto        | <monto>            |
    Then debería ver el mensaje "Bill Payment Complete"
    And debería ver el detalle del pago a "<beneficiario>" por el monto "<monto>" desde su cuenta principal

    Examples:
      | beneficiario | monto  |
      | Luz del Sur  | 120.50 |
      | Sedapal      | 45     |

  @validaciones
  Scenario: Cuentas del beneficiario que no coinciden
    When paga el siguiente servicio:
      | nombre       | Luz del Sur        |
      | direccion    | Av. Los Olivos 123 |
      | ciudad       | Lima               |
      | estado       | Lima               |
      | codigoPostal | 15001              |
      | telefono     | 999888777          |
      | cuenta       | 12345678           |
      | verificacion | 87654321           |
      | monto        | 120.50             |
    Then debería ver el error "The account numbers do not match."
