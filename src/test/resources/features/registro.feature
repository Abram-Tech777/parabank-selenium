# Pregunta 1: Registro de clientes
#
# Escribe aquí la Feature de registro (etiqueta @registro).
#
# Escenario 1 (@smoke): registro exitoso con un usuario generado dinámicamente.
#   Resultado esperado:
#     título  -> "Welcome <usuario>"
#     mensaje -> "Your account was created successfully. You are now logged in."
#
# Escenario 2 (@validaciones): Scenario Outline con al menos tres ejemplos.
#   nombre vacío                      -> "First name is required."
#   número de seguro social vacío     -> "Social Security Number is required."
#   confirmación de contraseña distinta -> "Passwords did not match."
#
# Usa una tabla de datos vertical para el formulario y conviértela al modelo Cliente.
