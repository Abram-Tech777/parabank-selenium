# Pregunta 3: Pago de servicios (Bill Pay)
#
# Escribe aquí la Feature de pagos (etiqueta @pagos).
# Reutiliza el paso "Given que Ana es un cliente registrado en ParaBank".
#
# Escenario 1 (@regresion): Scenario Outline con dos pagos desde la cuenta principal.
#   beneficiario "Luz del Sur", monto 120.50
#   beneficiario "Sedapal",     monto 45
#   Resultado esperado:
#     título  -> "Bill Payment Complete"
#     mensaje -> "Bill Payment to <beneficiario> in the amount of $<monto> from account <cuenta principal> was successful."
#     (el monto se muestra con dos decimales, por ejemplo $45.00)
#
# Escenario 2 (@validaciones): la cuenta de verificación no coincide con el número de cuenta.
#   mensaje -> "The account numbers do not match."
